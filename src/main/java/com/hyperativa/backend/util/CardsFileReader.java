package com.hyperativa.backend.util;

import com.hyperativa.backend.model.Card;
import com.hyperativa.backend.exception.InvalidBatchFileException;
import lombok.AllArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
public class CardsFileReader {
    private MultipartFile multipartFile;

    public List<Card> getCards() {
        List<Card> cards = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(multipartFile.getInputStream(), StandardCharsets.UTF_8))) {
            List<String> lines = reader.lines().toList();

            if (lines.size() < 2) {
                throw new InvalidBatchFileException("Invalid batch file: must contain at least a header and a trailer.");
            }

            long fileSize = lines.size() - 2;

            String firstLine = lines.getFirst();
            LocalDate batchDate = LocalDate.parse(firstLine.substring(29, 37).trim(), DateTimeFormatter.ofPattern("yyyyMMdd"));
            String batchName = firstLine.substring(0, 29).trim();
            String batchId = firstLine.substring(37, 45).trim();
            int batchSize = Integer.parseInt(firstLine.substring(45, 51).trim());

            if (batchSize != fileSize) {
                throw new InvalidBatchFileException("Invalid batch file: header batch size does not match the number of card records.");
            }

            for (int i = 1; i <= fileSize; i++) {
                cards.add(createFileFromLine(lines.get(i), batchName, batchDate, batchId));
            }

            return cards;
        } catch (IOException | IndexOutOfBoundsException | NumberFormatException e) {
            throw new InvalidBatchFileException("Invalid batch file: " + e.getMessage());
        }
    }

    private static Card createFileFromLine(String line, String batchName, LocalDate batchDate, String batchId) {
        String cardNumber = line.substring(7, 26);
        String numberInBatch = line.substring(1, 7);
        Card card = new Card();
        card.setCardNumber(cardNumber.trim());
        card.setNumberInBatch(numberInBatch.trim());
        card.setBatchName(batchName.trim());
        card.setBatchDate(batchDate);
        card.setBatchId(batchId.trim());
        return card;
    }
}
