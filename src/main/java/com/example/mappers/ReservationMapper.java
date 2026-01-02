package com.example.mappers;

import com.example.dto.ReservationResponseDTO;
import com.example.entities.Reservation;
import org.springframework.stereotype.Component;

@Component
public class ReservationMapper {

    public ReservationResponseDTO toDto(Reservation r) {
        if (r == null) return null;

        return ReservationResponseDTO.builder()
                .id(r.getId())

                .clientId(r.getClient() != null ? r.getClient().getId() : null)
                .clientNom(r.getClient() != null ? r.getClient().getNom() : null)
                .clientPrenom(r.getClient() != null ? r.getClient().getPrenom() : null)
                .clientEmail(r.getClient() != null ? r.getClient().getEmail() : null)

                .chambreId(r.getChambre() != null ? r.getChambre().getId() : null)
                .chambreType(r.getChambre() != null ? r.getChambre().getType() : null)
                .chambrePrix(r.getChambre() != null ? r.getChambre().getPrix() : null)

                .dateDebut(r.getDateDebut() != null ? r.getDateDebut().toString() : null)
                .dateFin(r.getDateFin() != null ? r.getDateFin().toString() : null)

                .preferences(r.getPreferences())
                .build();
    }
}
