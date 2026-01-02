package com.example.soap.dto;

import com.example.soap.dto.CreateReservationRequest;
import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "CreateReservationResponse", namespace = "http://example.com/reservation")
public class CreateReservationResponse {

    @XmlElement(required = true)
    private Long reservationId;

    public Long getReservationId() {
        return reservationId;
    }

    public void setReservationId(Long reservationId) {
        this.reservationId = reservationId;
    }
}
