package com.example.bk.dtos;

import lombok.Data;

@Data
public class DemandeTransferDTO {
    private String compteSource;
    private String compteDestination;
    private double montant;
    private String description;
}