package com.hyperativa.backend.model;

import lombok.Data;

import java.time.LocalDate;

@Data
public class Card {
    private String batchId;
    private String batchName;
    private String numberInBatch;
    private String cardNumber;
    private LocalDate batchDate;
}
