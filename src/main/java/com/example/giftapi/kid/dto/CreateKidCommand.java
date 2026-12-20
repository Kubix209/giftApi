package com.example.giftapi.kid.dto;

import com.example.giftapi.kid.model.Kid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;
import java.util.HashSet;

public record CreateKidCommand(
        @NotNull(message = "NULL_VALUE")
        @Pattern(regexp = "[A-Z][a-z]{0,18}", message = "PATTERN_MISMATCH")
        String firstName,
        @NotNull(message = "NULL_VALUE")
        @Pattern(regexp = "[A-Z][a-z]{0,18}", message = "PATTERN_MISMATCH")
        String lastName,
        @NotNull(message = "NULL_VALUE")
        @PastOrPresent(message = "BIRTH_DATE_IN_FUTURE")
        LocalDate birthDay
) {
    public static Kid toEntity(CreateKidCommand command) {
        return Kid.builder()
                .firstName(command.firstName())
                .lastName(command.lastName())
                .birthDay(command.birthDay())
                .gift(new HashSet<>())
                .build();
    }
}
