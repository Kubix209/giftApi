package com.example.giftapi.kid.dto;

import com.example.giftapi.kid.model.Kid;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public record UpdateKidCommand(
        @Pattern(regexp = "[A-Z][a-z]{0,18}", message = "PATTERN_MISMATCH")
        String firstName,
        @Pattern(regexp = "[A-Z][a-z]{0,18}", message = "PATTERN_MISMATCH")
        String lastName,
        @PastOrPresent(message = "BIRTH_DATE_IN_FUTURE")
        LocalDate birthDay
) {
    public static Kid updateEntity(UpdateKidCommand command, Kid kid) {
        if (command.firstName() != null) {
            kid.setFirstName(command.firstName());
        }
        if (command.lastName() != null) {
            kid.setLastName(command.lastName());
        }
        if (command.birthDay() != null) {
            kid.setBirthDay(command.birthDay());
        }
        return kid;
    }
}
