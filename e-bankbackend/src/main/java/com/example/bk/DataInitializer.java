package com.example.bk;
import com.example.bk.entities.Client;
import com.example.bk.entities.User;
import com.example.bk.repositories.ClientRepository;
import com.example.bk.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Créer l'admin si n'existe pas
        if (!userRepository.existsByEmail("ibtihal@bank.com")) {
            User admin = new User();
            admin.setEmail("ibtihal@bank.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setNom("Ibtihal Admin");
            admin.setRoles(Set.of("ROLE_ADMIN"));
            userRepository.save(admin);
            System.out.println("✅ Admin créé : ibtihal@bank.com / admin123");
        }

        // Créer un utilisateur client pour chaque client existant sans user
        for (Client client : clientRepository.findAll()) {
            String clientEmail = client.getEmail();
            if (!userRepository.existsByEmail(clientEmail)) {
                User userClient = new User();
                userClient.setEmail(clientEmail);
                userClient.setPassword(passwordEncoder.encode("client123")); // Mot de passe par défaut
                userClient.setNom(client.getNom());
                userClient.setRoles(Set.of("ROLE_CLIENT"));
                userClient.setClient(client);
                userRepository.save(userClient);
                System.out.println("✅ Client user créé : " + clientEmail + " / client123");
            }
        }
    }
}