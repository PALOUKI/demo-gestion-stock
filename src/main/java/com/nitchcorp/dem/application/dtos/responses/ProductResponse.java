package com.nitchcorp.dem.application.dtos.responses;

public record ProductResponse(
        String trackingId,
        String name,
        String description,
        Double price,
        int quantity
) {
}
