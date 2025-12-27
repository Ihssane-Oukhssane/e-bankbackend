package com.example.bk.dtos;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CompteEpargneDTO extends CompteBancaireDTO {
    private double tauxInteret; // ✅ Spécifique au compte épargne
}