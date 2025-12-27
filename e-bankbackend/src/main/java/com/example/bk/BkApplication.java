package com.example.bk;

import com.example.bk.dtos.ClientDTO;
import com.example.bk.dtos.CompteBancaireDTO;
import com.example.bk.dtos.CompteCourantDTO;
import com.example.bk.dtos.CompteEpargneDTO;
import com.example.bk.exceptions.ClientNotFoundException;
import com.example.bk.exceptions.CompteBancaireNotFoundException;
import com.example.bk.exceptions.SoldeNotSufficientException;
import com.example.bk.services.BanqueService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.stream.Stream;

@SpringBootApplication
public class BkApplication {

    public static void main(String[] args) {
        System.out.println("🚀 L'application BK démarre...");
        SpringApplication.run(BkApplication.class, args);
        System.out.println("✅ Application démarrée avec succès !");
    }

    @Bean
    CommandLineRunner start(BanqueService banqueService) {
        return args -> {

            // ✅ CORRECTION : empêcher la duplication des données
            if (!banqueService.listClients().isEmpty()) {
                System.out.println("📌 Données déjà présentes — initialisation ignorée");
                return;
            }

            // Création des clients
            Stream.of("Ibtihal", "Ihssane", "Houda").forEach(name -> {
                ClientDTO clientDTO = new ClientDTO();
                clientDTO.setNom(name);
                clientDTO.setEmail(name + "@gmail.com");
                banqueService.saveClient(clientDTO);
            });

            // Création des comptes pour chaque client
            banqueService.listClients().forEach(client -> {
                try {
                    banqueService.saveCompteCourant(
                            Math.random() * 90000,
                            9000,
                            client.getId()
                    );
                    banqueService.saveCompteEpargne(
                            Math.random() * 120000,
                            5.5,
                            client.getId()
                    );
                } catch (ClientNotFoundException e) {
                    e.printStackTrace();
                }
            });

            // Effectuer des opérations aléatoires sur les comptes
            List<CompteBancaireDTO> comptes = banqueService.listCompteBancaire();
            for (CompteBancaireDTO compte : comptes) {
                for (int i = 0; i < 10; i++) {
                    String compteId;

                    if (compte instanceof CompteEpargneDTO) {
                        compteId = ((CompteEpargneDTO) compte).getId();
                    } else {
                        compteId = ((CompteCourantDTO) compte).getId();
                    }

                    try {
                        banqueService.credit(
                                compteId,
                                10000 + Math.random() * 120000,
                                "Credit"
                        );
                        banqueService.debit(
                                compteId,
                                1000 + Math.random() * 9000,
                                "Debit"
                        );
                    } catch (CompteBancaireNotFoundException | SoldeNotSufficientException e) {
                        e.printStackTrace();
                    }
                }
            }
        };
    }
}