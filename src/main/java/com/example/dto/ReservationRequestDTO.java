package com.example.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class ReservationRequestDTO {
    private Long clientId;
    private Long chambreId;
    private String dateDebut;   // "2026-02-10"
    private String dateFin;     // "2026-02-15"
    private String preferences;
}
