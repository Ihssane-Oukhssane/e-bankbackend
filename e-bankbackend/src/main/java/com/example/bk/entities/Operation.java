package com.example.bk.entities;

import com.example.bk.enums.TypeOp;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Operation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Date dateOp;
    private double montant;

    @Enumerated(EnumType.STRING)
    private TypeOp type;

    private String description;

    @ManyToOne
    @JoinColumn(name = "compte_id")
    private CompteBancaire compte; // ✅ NOM ALIGNÉ
}
