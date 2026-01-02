package com.example.repositories;

import com.example.entities.Chambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {

    // Exemple : récupérer uniquement les chambres disponibles
    List<Chambre> findByDisponibleTrue();
}
