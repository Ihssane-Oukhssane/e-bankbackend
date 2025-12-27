package com.example.bk.repositories;

import com.example.bk.entities.Client;
import org.springframework.data.jpa.repository.Query;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {
    @Query("SELECT c FROM Client c WHERE c.nom LIKE :kw")
    List<Client> searchClient(@Param("kw") String keyword);
}