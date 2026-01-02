package com.example.soap.dto;

import jakarta.xml.bind.annotation.*;
import com.example.soap.dto.CreateReservationRequest;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "CreateReservationRequest", namespace = "http://example.com/reservation")
public class CreateReservationRequest {

    @XmlElement(required = true)
    private Long clientId;

    @XmlElement(required = true)
    private Long chambreId;

    @XmlElement(required = true)
    private String dateDebut;

    @XmlElement(required = true)
    private String dateFin;

    private String preferences;

    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }

    public Long getChambreId() { return chambreId; }
    public void setChambreId(Long chambreId) { this.chambreId = chambreId; }

    public String getDateDebut() { return dateDebut; }
    public void setDateDebut(String dateDebut) { this.dateDebut = dateDebut; }

    public String getDateFin() { return dateFin; }
    public void setDateFin(String dateFin) { this.dateFin = dateFin; }

    public String getPreferences() { return preferences; }
    public void setPreferences(String preferences) { this.preferences = preferences; }
}
