package com.example.bk.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("EP")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CompteEpargne extends CompteBancaire {

    private double tauxInteret;
}
