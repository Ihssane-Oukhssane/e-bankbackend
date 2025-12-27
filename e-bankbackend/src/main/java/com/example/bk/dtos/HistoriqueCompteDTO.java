package com.example.bk.dtos;

import lombok.Data;

import java.util.List;
@Data
public class HistoriqueCompteDTO {
    private String compteId;
    private double solde;
    private int currentPage;
    private int totalPages;
    private int pageSize;
    private List<OperationDTO> OperationDTOS;
}