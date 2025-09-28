package com.hyperativa.backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Entity
public class Card {
    @Id
    private String id;
    private String batchId;
    private String batchName;
    private String numberInBatch;
    private String cardNumber;
    private LocalDate batchDate;

    public Card(){
        this.id = UUID.randomUUID().toString();
    }
}
