package com.example.soap;

import com.example.entities.Reservation;
import com.example.services.ReservationService;
import com.example.soap.dto.CreateReservationRequest;
import com.example.soap.dto.CreateReservationResponse;
import org.springframework.ws.server.endpoint.annotation.*;


@Endpoint
public class ReservationSoapEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/reservation";

    private final ReservationService reservationService;

    public ReservationSoapEndpoint(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CreateReservationRequest")
    @ResponsePayload
    public CreateReservationResponse createReservation(
            @RequestPayload CreateReservationRequest request
    ) {


        Reservation reservation = reservationService.createFromIds(
                request.getClientId(),
                request.getChambreId(),
                request.getDateDebut(),
                request.getDateFin(),
                request.getPreferences()
        );


        CreateReservationResponse response = new CreateReservationResponse();


        response.setReservationId(reservation.getId());

        return response;
    }
}
