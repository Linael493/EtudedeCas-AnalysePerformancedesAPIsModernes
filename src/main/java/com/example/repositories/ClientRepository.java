package com.example.repositories;

import com.example.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    // Recherche par email (utile pour éviter les doublons)
    Client findByEmail(String email);
}
