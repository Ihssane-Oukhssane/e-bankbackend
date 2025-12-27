package com.example.bk.services;


import com.example.bk.dtos.*;
import com.example.bk.exceptions.ClientNotFoundException;
import com.example.bk.exceptions.CompteBancaireNotFoundException;
import com.example.bk.exceptions.SoldeNotSufficientException;

import java.util.List;

public interface BanqueService {

    ClientDTO saveClient(ClientDTO clientDTO);

    CompteCourantDTO saveCompteCourant(double initialSolde, double decouvert, Long clientId)
            throws ClientNotFoundException;

    CompteEpargneDTO saveCompteEpargne(double initialSolde, double tauxInteret, Long clientId)
            throws ClientNotFoundException;

    List<ClientDTO> listClients();

    CompteBancaireDTO getCompteBancaire(String compteId) throws CompteBancaireNotFoundException;

    void debit(String compteId, double montant, String description)
            throws CompteBancaireNotFoundException, SoldeNotSufficientException;

    void credit(String compteId, double montant, String description)
            throws CompteBancaireNotFoundException;

    void virement(String compteIdSource, String compteIdDestination, double montant)
            throws CompteBancaireNotFoundException, SoldeNotSufficientException;

    List<CompteBancaireDTO> listCompteBancaire();

    ClientDTO getClient(Long clientId) throws ClientNotFoundException;

    ClientDTO updateClient(ClientDTO clientDTO);

    void deleteClient(Long clientId);

    List<OperationDTO> Historique(String compteId)throws CompteBancaireNotFoundException;

    HistoriqueCompteDTO getHistorique(String compteId, int page, int size)
            throws CompteBancaireNotFoundException;

    List<ClientDTO> searchClients(String keyword);

    List<CompteBancaireDTO> getComptesByClient(Long clientId) throws ClientNotFoundException;
    DashboardDTO getDashboardStats();
}

