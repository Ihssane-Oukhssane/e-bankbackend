package com.example.bk.entities;


import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("COUR")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CompteCourant extends  CompteBancaire{

    private double decouvert;
}
