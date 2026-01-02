package com.example.services;

import com.example.dto.ReservationRequest;
import com.example.entities.Reservation;
import com.example.repositories.ChambreRepository;
import com.example.repositories.ClientRepository;
import com.example.repositories.ReservationRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

import java.util.List;

@Service
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository reservationRepository;
    private final ClientRepository clientRepository;
    private final ChambreRepository chambreRepository;

    public ReservationServiceImpl(ReservationRepository reservationRepository,
                                  ClientRepository clientRepository,
                                  ChambreRepository chambreRepository) {
        this.reservationRepository = reservationRepository;
        this.clientRepository = clientRepository;
        this.chambreRepository = chambreRepository;
    }


    @Override
    public Reservation createFromIds(Long clientId,
                                     Long chambreId,
                                     String dateDebut,
                                     String dateFin,
                                     String preferences) {

        ReservationRequest req = new ReservationRequest();
        req.setClientId(clientId);
        req.setChambreId(chambreId);

        // Ici on parse les paramètres String reçus
        req.setDateDebut(LocalDate.parse(dateDebut));
        req.setDateFin(LocalDate.parse(dateFin));

        req.setPreferences(preferences);

        return create(req);
    }


    @Override
    public Reservation create(ReservationRequest req) {
        if (req.getClientId() == null || req.getChambreId() == null) {
            throw new IllegalArgumentException("clientId et chambreId sont obligatoires");
        }

        var client = clientRepository.findById(req.getClientId())
                .orElseThrow(() -> new IllegalArgumentException("Client introuvable: " + req.getClientId()));

        var chambre = chambreRepository.findById(req.getChambreId())
                .orElseThrow(() -> new IllegalArgumentException("Chambre introuvable: " + req.getChambreId()));

        var r = new Reservation();
        r.setClient(client);
        r.setChambre(chambre);
        r.setDateDebut(req.getDateDebut());
        r.setDateFin(req.getDateFin());
        r.setPreferences(req.getPreferences());

        return reservationRepository.save(r);
    }

    @Override
    public Reservation update(Long id, ReservationRequest req) {
        Reservation existing = reservationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Reservation introuvable: " + id));

        if (req.getClientId() != null) {
            var client = clientRepository.findById(req.getClientId())
                    .orElseThrow(() -> new IllegalArgumentException("Client introuvable: " + req.getClientId()));
            existing.setClient(client);
        }

        if (req.getChambreId() != null) {
            var chambre = chambreRepository.findById(req.getChambreId())
                    .orElseThrow(() -> new IllegalArgumentException("Chambre introuvable: " + req.getChambreId()));
            existing.setChambre(chambre);
        }

        if (req.getDateDebut() != null) existing.setDateDebut(req.getDateDebut());
        if (req.getDateFin() != null) existing.setDateFin(req.getDateFin());
        if (req.getPreferences() != null) existing.setPreferences(req.getPreferences());

        return reservationRepository.save(existing);
    }

    @Override
    public Reservation findById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Reservation introuvable: " + id));
    }

    @Override
    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    @Override
    public void delete(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new IllegalArgumentException("Reservation introuvable: " + id);
        }
        reservationRepository.deleteById(id);
    }
}
