package com.example.bk.entities;

import com.example.bk.enums.StatCompte;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)// SINGLE_TABLE ga3 les classes li ghadi
// itstockaw hna aytstokaw f une seule table u khass ndero drr
@DiscriminatorColumn(name = "TYPE", length = 4)
@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class CompteBancaire {

    @Id
    private String id;

    private double solde;

    @Temporal(TemporalType.TIMESTAMP) // date + heure
    private Date dateCreation;

    @Enumerated(EnumType.STRING)
    private StatCompte status;

    @ManyToOne
    // un compte concerne un client plusieurs compte pour un client
    @JoinColumn(name = "client_id")
    private Client client;

    @OneToMany(
            mappedBy = "compte",
            fetch = FetchType.LAZY, // EAGER charger kulshi hta les operations mablansh hit aycharger kulshi wakha matkunsh mhtajha
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Operation> operations;
}
