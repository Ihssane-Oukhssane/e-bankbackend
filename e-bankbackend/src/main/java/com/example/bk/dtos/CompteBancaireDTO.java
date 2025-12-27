package com.example.bk.dtos;

import com.example.bk.enums.StatCompte;
import lombok.Data;
import java.util.Date;

@Data
public class CompteBancaireDTO {
    private String id;
    private String type; // "COURANT" ou "EPARGNE"
    private double solde;
    private Date createdAt;
    private StatCompte status;
    private ClientDTO clientdto; // ✅ Commun aux deux types de comptes
}
