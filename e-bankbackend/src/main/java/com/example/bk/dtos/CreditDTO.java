package com.example.bk.dtos;

import lombok.Data;

@Data
public class CreditDTO {
    private String compteId;
    private double montant;
    private String description;
}
