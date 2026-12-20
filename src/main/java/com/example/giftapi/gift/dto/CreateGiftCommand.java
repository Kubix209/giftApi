package com.example.giftapi.gift.dto;

import com.example.giftapi.gift.model.Gift;
import com.example.giftapi.kid.model.Kid;
import jakarta.validation.constraints.*;

public record CreateGiftCommand(
        @NotBlank(message = "BLANK_VALUE")
        @Size(max = 100)
        String name,
        @NotNull(message = "NULL_VALUE")
        @Positive(message = "NON_POSITIVE_VALUE")
        Double price
) {
    public static Gift toEntity(CreateGiftCommand command, Kid kid) {
        return Gift.builder()
                .name(command.name())
                .price(command.price())
                .kid(kid)
                .build();
    }
}
