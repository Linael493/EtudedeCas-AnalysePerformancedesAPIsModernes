package com.example.services;

import com.example.dto.ReservationRequest;
import com.example.entities.Reservation;

import java.util.List;

public interface ReservationService {

    Reservation create(ReservationRequest req);


    Reservation createFromIds(
            Long clientId,
            Long chambreId,
            String dateDebut,
            String dateFin,
            String preferences
    );

    Reservation update(Long id, ReservationRequest req);

    Reservation findById(Long id);

    List<Reservation> findAll();

    void delete(Long id);
}
