package com.example.giftapi.gift.dto;

import com.example.giftapi.gift.model.Gift;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record UpdateGiftCommand(
        @Pattern(regexp = "(?s).*\\S.*", message = "BLANK_VALUE")
        @Size(max = 100)
        String name,
        @Positive(message = "NON_POSITIVE_VALUE")
        Double price
) {
    public static Gift updateEntity(UpdateGiftCommand command, Gift gift) {
        if (command.name != null) {
            gift.setName(command.name());
        }
        if (command.price != null) {
            gift.setPrice(command.price());
        }

        return gift;
    }
}