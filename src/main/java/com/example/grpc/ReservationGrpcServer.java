package com.example.grpc;

import com.example.dto.ReservationRequest;
import com.example.entities.Reservation;
import com.example.services.ReservationService;
import com.example.soap.dto.CreateReservationResponse;
import net.devh.boot.grpc.server.service.GrpcService;

import java.time.LocalDate;
import java.util.stream.Collectors;

@GrpcService
public class ReservationGrpcServer extends ReservationGrpcServiceGrpc.ReservationGrpcServiceImplBase {

    private final ReservationService reservationService;

    public ReservationGrpcServer(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @Override
    public void createReservation(CreateReservationRequest request,
                                  io.grpc.stub.StreamObserver<CreateReservationResponse> responseObserver) {

        ReservationRequest req = new ReservationRequest();
        req.setClientId(request.getClientId());
        req.setChambreId(request.getChambreId());
        req.setDateDebut(LocalDate.parse(request.getDateDebut()));
        req.setDateFin(LocalDate.parse(request.getDateFin()));
        req.setPreferences(request.getPreferences());

        Reservation saved = reservationService.create(req);

        CreateReservationResponse resp = CreateReservationResponse.newBuilder()
                .setReservationId(saved.getId())
                .build();

        responseObserver.onNext(resp);
        responseObserver.onCompleted();
    }

    @Override
    public void getAllReservations(Empty request,
                                   io.grpc.stub.StreamObserver<ReservationListResponse> responseObserver) {

        var list = reservationService.findAll().stream()
                .map(r -> ReservationItem.newBuilder()
                        .setId(r.getId())
                        .setClientId(r.getClient().getId())
                        .setChambreId(r.getChambre().getId())
                        .setDateDebut(r.getDateDebut().toString())
                        .setDateFin(r.getDateFin().toString())
                        .setPreferences(r.getPreferences() == null ? "" : r.getPreferences())
                        .build())
                .collect(Collectors.toList());

        ReservationListResponse resp = ReservationListResponse.newBuilder()
                .addAllReservations(list)
                .build();

        responseObserver.onNext(resp);
        responseObserver.onCompleted();
    }
}
