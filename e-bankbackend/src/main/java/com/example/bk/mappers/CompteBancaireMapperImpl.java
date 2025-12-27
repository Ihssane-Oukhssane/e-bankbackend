package com.example.bk.mappers;

import com.example.bk.dtos.ClientDTO;
import com.example.bk.dtos.CompteCourantDTO;
import com.example.bk.dtos.CompteEpargneDTO;
import com.example.bk.dtos.OperationDTO;
import com.example.bk.entities.Client;
import com.example.bk.entities.CompteCourant;
import com.example.bk.entities.CompteEpargne;
import com.example.bk.entities.Operation;
import org.springframework.stereotype.Service;

@Service
public class CompteBancaireMapperImpl {

    // ------------------- Client -------------------
    public ClientDTO fromClient(Client client) {
        ClientDTO dto = new ClientDTO();
        dto.setId(client.getId());
        dto.setNom(client.getNom());
        dto.setEmail(client.getEmail());
        return dto;
    }

    public Client fromClientDTO(ClientDTO dto) {
        Client client = new Client();
        client.setId(dto.getId());
        client.setNom(dto.getNom());
        client.setEmail(dto.getEmail());
        return client;
    }

    // ------------------- Compte Epargne -------------------
    public CompteEpargneDTO fromCompteEpargne(CompteEpargne compte) {
        CompteEpargneDTO dto = new CompteEpargneDTO();
        dto.setId(compte.getId());
        dto.setSolde(compte.getSolde());
        dto.setCreatedAt(compte.getDateCreation());
        dto.setTauxInteret(compte.getTauxInteret());
        dto.setStatus(compte.getStatus());
        dto.setType("EPARGNE");
        // ✅ CORRECTION : utiliser clientdto au lieu de customerDTO
        if (compte.getClient() != null) {
            dto.setClientdto(fromClient(compte.getClient()));
        }
        return dto;
    }

    public CompteEpargne fromCompteEpargneDTO(CompteEpargneDTO dto) {
        CompteEpargne compte = new CompteEpargne();
        compte.setId(dto.getId());
        compte.setSolde(dto.getSolde());
        compte.setDateCreation(dto.getCreatedAt());
        compte.setTauxInteret(dto.getTauxInteret());
        compte.setStatus(dto.getStatus());
        if (dto.getClientdto() != null) {
            compte.setClient(fromClientDTO(dto.getClientdto()));
        }
        return compte;
    }

    // ------------------- Compte Courant -------------------
    public CompteCourantDTO fromCompteCourant(CompteCourant compte) {
        CompteCourantDTO dto = new CompteCourantDTO();
        dto.setId(compte.getId());
        dto.setSolde(compte.getSolde());
        dto.setCreatedAt(compte.getDateCreation());
        dto.setDecouvert(compte.getDecouvert());
        dto.setStatus(compte.getStatus());
        dto.setType("COURANT");
        if (compte.getClient() != null) {
            dto.setClientdto(fromClient(compte.getClient()));
        }
        return dto;
    }

    public CompteCourant fromCompteCourantDTO(CompteCourantDTO dto) {
        CompteCourant compte = new CompteCourant();
        compte.setId(dto.getId());
        compte.setSolde(dto.getSolde());
        compte.setDateCreation(dto.getCreatedAt());
        compte.setDecouvert(dto.getDecouvert());
        compte.setStatus(dto.getStatus());
        if (dto.getClientdto() != null) {
            compte.setClient(fromClientDTO(dto.getClientdto()));
        }
        return compte;
    }

    // ------------------- Operation -------------------
    public OperationDTO fromOperation(Operation operation) {
        OperationDTO dto = new OperationDTO();
        dto.setId(operation.getId());
        dto.setMontant(operation.getMontant());
        dto.setOperationDate(operation.getDateOp());
        dto.setType(operation.getType());
        dto.setDescription(operation.getDescription());
        return dto;
    }
}