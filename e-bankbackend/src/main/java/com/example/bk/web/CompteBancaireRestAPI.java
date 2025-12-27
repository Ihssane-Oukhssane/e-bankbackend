package com.example.bk.web;


import com.example.bk.dtos.*;
import com.example.bk.exceptions.ClientNotFoundException;
import com.example.bk.exceptions.CompteBancaireNotFoundException;
import com.example.bk.exceptions.SoldeNotSufficientException;
import com.example.bk.security.CustomAuthenticationDetails;
import com.example.bk.services.BanqueService;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/api")
public class CompteBancaireRestAPI {

    private final BanqueService banqueService;

    public CompteBancaireRestAPI(BanqueService banqueService) {
        this.banqueService = banqueService;
    }

    private Long getAuthenticatedClientId(Authentication auth) {
        if (auth.getDetails() instanceof CustomAuthenticationDetails) {
            return ((CustomAuthenticationDetails) auth.getDetails()).getClientId();
        }
        return null;
    }

    // ===================== COMPTES =====================

    @GetMapping("/accounts/{accountId}")
    public CompteBancaireDTO getCompteBancaire(@PathVariable String accountId, Authentication auth)
            throws CompteBancaireNotFoundException {
        CompteBancaireDTO compte = banqueService.getCompteBancaire(accountId);

        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_CLIENT"))) {
            Long authenticatedClientId = getAuthenticatedClientId(auth);
            if (compte.getClientdto() == null || !compte.getClientdto().getId().equals(authenticatedClientId)) {
                throw new RuntimeException("Accès non autorisé à ce compte");
            }
        }

        return compte;
    }

    @GetMapping("/accounts")
    @PreAuthorize("hasRole('ADMIN')")
    public List<CompteBancaireDTO> listComptes() {
        return banqueService.listCompteBancaire();
    }

    @GetMapping("/accounts/{accountId}/operations")
    public List<OperationDTO> getHistorique(@PathVariable String compteId, Authentication auth)
            throws CompteBancaireNotFoundException {
        CompteBancaireDTO compte = banqueService.getCompteBancaire(compteId);

        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_CLIENT"))) {
            Long authenticatedClientId = getAuthenticatedClientId(auth);
            if (compte.getClientdto() == null || !compte.getClientdto().getId().equals(authenticatedClientId)) {
                throw new RuntimeException("Accès non autorisé");
            }
        }

        return banqueService.Historique(compteId);
    }

    @GetMapping("/accounts/{accountId}/pageOperations")
    public HistoriqueCompteDTO getHistorique(
            @PathVariable("accountId") String compteId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            Authentication auth
    ) throws CompteBancaireNotFoundException {

        CompteBancaireDTO compte = banqueService.getCompteBancaire(compteId);

        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_CLIENT"))) {
            Long authenticatedClientId = getAuthenticatedClientId(auth);
            if (compte.getClientdto() == null ||
                    !compte.getClientdto().getId().equals(authenticatedClientId)) {
                throw new RuntimeException("Accès non autorisé");
            }
        }

        return banqueService.getHistorique(compteId, page, size);
    }


    // ===================== OPÉRATIONS =====================

    @PostMapping("/accounts/debit")
    public DebitDTO debit(@RequestBody DebitDTO dto, Authentication auth)
            throws CompteBancaireNotFoundException, SoldeNotSufficientException {

        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_CLIENT"))) {
            CompteBancaireDTO compte = banqueService.getCompteBancaire(dto.getId());
            Long authenticatedClientId = getAuthenticatedClientId(auth);
            if (compte.getClientdto() == null || !compte.getClientdto().getId().equals(authenticatedClientId)) {
                throw new RuntimeException("Vous ne pouvez débiter que vos propres comptes");
            }
        }

        banqueService.debit(dto.getId(), dto.getMontant(), dto.getDescription());
        return dto;
    }

    @PostMapping("/accounts/credit")
    public CreditDTO credit(@RequestBody CreditDTO dto, Authentication auth)
            throws CompteBancaireNotFoundException {

        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_CLIENT"))) {
            CompteBancaireDTO compte = banqueService.getCompteBancaire(dto.getCompteId());
            Long authenticatedClientId = getAuthenticatedClientId(auth);
            if (compte.getClientdto() == null || !compte.getClientdto().getId().equals(authenticatedClientId)) {
                throw new RuntimeException("Vous ne pouvez créditer que vos propres comptes");
            }
        }

        banqueService.credit(dto.getCompteId(), dto.getMontant(), dto.getDescription());
        return dto;
    }

    @PostMapping("/accounts/transfer")
    public void transfer(@RequestBody DemandeTransferDTO dto, Authentication auth)
            throws CompteBancaireNotFoundException, SoldeNotSufficientException {

        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_CLIENT"))) {
            CompteBancaireDTO compteSource = banqueService.getCompteBancaire(dto.getCompteSource());
            Long authenticatedClientId = getAuthenticatedClientId(auth);
            if (compteSource.getClientdto() == null || !compteSource.getClientdto().getId().equals(authenticatedClientId)) {
                throw new RuntimeException("Vous ne pouvez faire des virements qu'à partir de vos propres comptes");
            }
        }

        banqueService.virement(dto.getCompteSource(), dto.getCompteDestination(), dto.getMontant());
    }

    // ===================== CLIENT → COMPTES =====================

    @GetMapping("/clients/{clientId}/accounts")
    public List<CompteBancaireDTO> getComptesByClient(@PathVariable Long clientId, Authentication auth)
            throws ClientNotFoundException {

        System.out.println("========================================");
        System.out.println("🔍 GET /clients/" + clientId + "/accounts");
        System.out.println("📧 Email: " + auth.getName());
        System.out.println("🔑 Authorities: " + auth.getAuthorities());
        System.out.println("📋 Details type: " + (auth.getDetails() != null ? auth.getDetails().getClass().getName() : "null"));

        Long authenticatedClientId = getAuthenticatedClientId(auth);
        System.out.println("👤 Authenticated Client ID: " + authenticatedClientId);
        System.out.println("🎯 Requested Client ID: " + clientId);

        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_CLIENT"))) {
            System.out.println("✅ User is CLIENT");
            if (authenticatedClientId == null) {
                System.err.println("❌ ERREUR : authenticatedClientId est NULL !");
                throw new RuntimeException("Client ID non trouvé dans le token");
            }
            if (!clientId.equals(authenticatedClientId)) {
                System.err.println("❌ ERREUR : Client ID mismatch ! Demandé: " + clientId + ", Authentifié: " + authenticatedClientId);
                throw new ResponseStatusException(
                        HttpStatus.FORBIDDEN,
                        "Accès non autorisé"
                );

            }
            System.out.println("✅ Accès autorisé");
        } else {
            System.out.println("✅ User is ADMIN - accès total");
        }

        System.out.println("========================================");

        return banqueService.getComptesByClient(clientId);
    }
}