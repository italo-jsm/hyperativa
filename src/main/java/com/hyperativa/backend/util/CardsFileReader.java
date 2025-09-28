package com.hyperativa.backend.util;

import com.hyperativa.backend.exception.InvalidBatchFileException;
import com.hyperativa.backend.model.Card;
import lombok.AllArgsConstructor;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@AllArgsConstructor
public class CardsFileReader {
    private File textFile;

    public List<Card> getCards(){
        List<Card> cards = new ArrayList<>();
        long fileSize = countLines() - 2;
        long cursor = 0;
        try(Scanner s = new Scanner(textFile)){
            String firstLine = s.nextLine();
            LocalDate batchDate = LocalDate.parse(firstLine.substring(29, 37).trim(), DateTimeFormatter.ofPattern("yyyyMMdd"));
            String batchName = firstLine.substring(0, 29).trim();
            String batchId = firstLine.substring(37, 45).trim();
            int batchSize = Integer.parseInt(firstLine.substring(45, 51).trim());
            if(batchSize != fileSize){
                throw new InvalidBatchFileException("Invalid batch file");
            }
            while(s.hasNextLine() && cursor < fileSize){
                cards.add(createFileFromLine(s.nextLine(), batchName, batchDate, batchId, cards));
                cursor++;
            }
            return cards;
        } catch (Exception e) {
            throw new InvalidBatchFileException("Invalid batch file");
        }
    }

    private static Card createFileFromLine(String line, String batchName, LocalDate batchDate, String batchId, List<Card> cards) {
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

    private long countLines(){
        try(var lines = Files.lines(textFile.toPath())) {
            return lines.count();
        } catch (IOException e) {
            throw new InvalidBatchFileException("Invalid batch file");
        }
    }
}
