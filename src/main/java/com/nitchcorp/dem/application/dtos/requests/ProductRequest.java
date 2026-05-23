package com.nitchcorp.dem.application.dtos.requests;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record ProductRequest(
        @NotBlank(message = "Name is required")
        @Pattern(
                regexp="^[^<>]*$",
                message="invalid characters in name"
        )
        String name,
        @Pattern(
                regexp="^[^<>]*$",
                message="invalid characters in description"
        )
        String description,


        Double price,

        @Min(value = 1, message = "La quantité doit être au moins de 1")
        @Digits(integer = 5, fraction = 0, message = "Format de quantité invalide")
        int quantity
) {
}
