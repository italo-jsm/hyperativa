package com.hyperativa.backend.util;

import com.hyperativa.backend.exception.InvalidBatchFileException;
import com.hyperativa.backend.model.Card;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.util.List;

public class CardsFileParserTest {

    CardsFileReader parser;

    @Test
    public void shouldParseTxtFile() throws IOException {
        parser = new CardsFileReader(new ClassPathResource("cards-valid.txt").getFile());
        List<Card> cards = parser.getCards();
        Assertions.assertEquals(10, cards.size());
    }

    @Test
    public void shouldThrowExceptionWhenFileIsInvalid() throws IOException {
        parser = new CardsFileReader(new ClassPathResource("cards-invalid.txt").getFile());
        try{
            parser.getCards();
        } catch (Exception e) {
            Assertions.assertInstanceOf(InvalidBatchFileException.class, e);
        }
    }
}
