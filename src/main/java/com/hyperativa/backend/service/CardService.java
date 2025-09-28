package com.hyperativa.backend.service;

import com.hyperativa.backend.config.security.HashUtil;
import com.hyperativa.backend.model.Card;
import com.hyperativa.backend.repository.CardRepository;
import com.hyperativa.backend.util.CardsFileReader;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository cardRepository;

    public void handleBatchFileUpload(MultipartFile batchFile){
        CardsFileReader cardsFileReader = new CardsFileReader(batchFile);
        List<Card> cards = cardsFileReader.getCards();
        cards
                .stream()
                .map(this::encryptCardNumber)
                .forEach(cardRepository::save);
    }

    public String saveCard(String cardNumber){
        Card card = new Card();
        card.setCardNumber(cardNumber);
        cardRepository.save(encryptCardNumber(card));
        return card.getId();
    }

    public Optional<String> cardExists(String cardNumber){
        Card card = new Card();
        card.setCardNumber(cardNumber);
        return cardRepository.findByCardNumber(encryptCardNumber(card).getCardNumber()).map(Card::getId);
    }

    private Card encryptCardNumber(Card card){
        card.setCardNumber(HashUtil.generateHash(card.getCardNumber()));
        return card;
    }
}
