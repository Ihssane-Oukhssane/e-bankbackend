package com.example.bk.web;

import com.example.bk.dtos.ClientDTO;
import com.example.bk.exceptions.ClientNotFoundException;
import com.example.bk.security.CustomAuthenticationDetails;
import com.example.bk.services.BanqueService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class ClientRestController {

    private final BanqueService banqueService;

    @GetMapping("/clients")
    @PreAuthorize("hasRole('ADMIN')")
    public List<ClientDTO> clients() {
        return banqueService.listClients();
    }

    @GetMapping("/clients/search")
    @PreAuthorize("hasRole('ADMIN')")
    public List<ClientDTO> searchClients(@RequestParam(name = "keyword", defaultValue = "") String keyword) {
        return banqueService.searchClients("%" + keyword + "%");
    }

    @GetMapping("/clients/{id}")
    public ClientDTO getClient(@PathVariable("id") Long clientId, Authentication auth) throws ClientNotFoundException {
        // Si CLIENT, vérifier qu'il demande bien ses propres infos
        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_CLIENT"))) {
            CustomAuthenticationDetails details = (CustomAuthenticationDetails) auth.getDetails();
            Long authenticatedClientId = details.getClientId();

            if (authenticatedClientId == null || !clientId.equals(authenticatedClientId)) {
                throw new RuntimeException("Accès non autorisé");
            }
        }
        return banqueService.getClient(clientId);
    }

    @PostMapping("/clients")
    @PreAuthorize("hasRole('ADMIN')")
    public ClientDTO saveClient(@RequestBody ClientDTO clientDTO) {
        return banqueService.saveClient(clientDTO);
    }

    @PutMapping("/clients/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ClientDTO updateClient(@PathVariable("id") Long clientId, @RequestBody ClientDTO clientDTO) {
        clientDTO.setId(clientId);
        return banqueService.updateClient(clientDTO);
    }

    @DeleteMapping("/clients/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteClient(@PathVariable("id") Long id) {
        banqueService.deleteClient(id);
    }
}