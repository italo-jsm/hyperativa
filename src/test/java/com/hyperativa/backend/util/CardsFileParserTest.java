package com.hyperativa.backend.util;

import com.hyperativa.backend.model.Card;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

public class CardsFileParserTest {

    CardsFileReader parser;

    @Test
    public void shouldParseTxtFile() throws IOException {
        try (FileInputStream fis = new FileInputStream(new ClassPathResource("cards-valid.txt").getFile())) {
            MultipartFile multipartFile = new MockMultipartFile(
                    "file",
                    "cards-valid.txt",
                    "text/plain",
                    fis
            );
            parser = new CardsFileReader(multipartFile);
            List<Card> cards = parser.getCards();
            Assertions.assertEquals(10, cards.size());
        }
    }
}
