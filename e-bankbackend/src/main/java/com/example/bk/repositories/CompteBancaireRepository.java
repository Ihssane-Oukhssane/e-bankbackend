package com.example.bk.repositories;

import com.example.bk.entities.Client;
import com.example.bk.entities.CompteBancaire;
import com.example.bk.entities.Operation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompteBancaireRepository extends JpaRepository<CompteBancaire, String> {
    List<CompteBancaire> findByClient(Client client);
}
