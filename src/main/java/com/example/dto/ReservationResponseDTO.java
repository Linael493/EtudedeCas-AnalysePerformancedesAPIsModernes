package com.example.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class ReservationResponseDTO {
    private Long id;

    private Long clientId;
    private String clientNom;
    private String clientPrenom;
    private String clientEmail;

    private Long chambreId;
    private String chambreType;
    private Double chambrePrix;

    private String dateDebut;
    private String dateFin;

    private String preferences;
}
