package com.example.graphql;

import com.example.dto.ReservationRequest;
import com.example.entities.Client;
import com.example.entities.Chambre;
import com.example.entities.Reservation;
import com.example.repositories.ClientRepository;
import com.example.repositories.ChambreRepository;
import com.example.services.ReservationService;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;

import java.time.LocalDate;
import java.util.List;

@Controller
public class HotelGraphQLController {

    private final ClientRepository clientRepository;
    private final ChambreRepository chambreRepository;
    private final ReservationService reservationService;

    public HotelGraphQLController(ClientRepository clientRepository,
                                  ChambreRepository chambreRepository,
                                  ReservationService reservationService) {
        this.clientRepository = clientRepository;
        this.chambreRepository = chambreRepository;
        this.reservationService = reservationService;
    }

    // -------- Queries --------
    @QueryMapping
    public List<Client> clients() {
        return clientRepository.findAll();
    }

    @QueryMapping
    public List<Chambre> chambres() {
        return chambreRepository.findAll();
    }

    @QueryMapping
    public List<Reservation> reservations() {
        return reservationService.findAll();
    }

    @QueryMapping
    public Reservation reservationById(@Argument Long id) {
        return reservationService.findById(id);
    }

    // -------- Mutations --------
    @MutationMapping
    public Reservation createReservation(@Argument ReservationInput input) {
        ReservationRequest req = new ReservationRequest();
        req.setClientId(input.clientId());
        req.setChambreId(input.chambreId());
        req.setDateDebut(LocalDate.parse(input.dateDebut()));
        req.setDateFin(LocalDate.parse(input.dateFin()));
        req.setPreferences(input.preferences());
        return reservationService.create(req);
    }

    @MutationMapping
    public Boolean deleteReservation(@Argument Long id) {
        reservationService.delete(id);
        return true;
    }

    // Input record (simple, propre)
    public record ReservationInput(
            Long clientId,
            Long chambreId,
            String dateDebut,
            String dateFin,
            String preferences
    ) {}
}
