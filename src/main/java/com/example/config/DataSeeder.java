package com.example.config;

import com.example.entities.Chambre;
import com.example.entities.Client;
import com.example.repositories.ChambreRepository;
import com.example.repositories.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initData(ClientRepository clientRepo, ChambreRepository chambreRepo) {
        return args -> {

            if (clientRepo.count() == 0) {
                clientRepo.save(Client.builder()
                        .nom("Mouna")
                        .prenom("ED-DAOUDI")
                        .email("Mouna@example.com")
                        .telephone("0701498645")
                        .build());

                clientRepo.save(Client.builder()
                        .nom("ATTNI")
                        .prenom("Khawla")
                        .email("khawla@example.com")
                        .telephone("0626209378")
                        .build());
            }

            if (chambreRepo.count() == 0) {
                chambreRepo.save(Chambre.builder()
                        .type("simple")
                        .prix(450.0)
                        .disponible(true)
                        .build());

                chambreRepo.save(Chambre.builder()
                        .type("double")
                        .prix(650.0)
                        .disponible(true)
                        .build());

                chambreRepo.save(Chambre.builder()
                        .type("suite")
                        .prix(1200.0)
                        .disponible(false)
                        .build());
            }
        };
    }
}
