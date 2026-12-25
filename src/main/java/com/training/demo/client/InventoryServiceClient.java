
package com.training.demo.client;

import org.springframework.web.client.RestClient;

import com.training.demo.client.dto.ReservationDto;
import com.training.demo.client.dto.ReserveStockRequest;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class InventoryServiceClient {

    private static final String SERVICE = "inventory-service";

    private final RestClient restClient;

    // Reserve stock
    public ReservationDto reserve(ReserveStockRequest request) {

        return RemoteCalls.execute(SERVICE, "reserve", () ->
                restClient.post()
                        .uri("/api/inventory/reservations")
                        .body(request)
                        .retrieve()
                        .body(ReservationDto.class));
    }

    // Confirm reservation
    public ReservationDto confirm(Long orderId) {

        return RemoteCalls.execute(SERVICE, "confirm", () ->
                restClient.post()
                        .uri("/api/inventory/reservations/{orderId}/confirm", orderId)
                        .retrieve()
                        .body(ReservationDto.class));
    }

    // Release reservation
    public void release(Long orderId) {

        RemoteCalls.execute(SERVICE, "release", () ->
                restClient.post()
                        .uri("/api/inventory/reservations/{orderId}/release", orderId)
                        .retrieve()
                        .toBodilessEntity());
    }
}
