package com.example.giftapi.kid.dto;


import com.example.giftapi.kid.model.Kid;
import lombok.Builder;

import java.time.LocalDate;

@Builder
public record KidDto(
        Long id,
        String firstName,
        String lastName,
        LocalDate birthDay
) {
    public static KidDto fromEntity(Kid kid) {
        return KidDto.builder()
                .id(kid.getId())
                .firstName(kid.getFirstName())
                .lastName(kid.getLastName())
                .birthDay(kid.getBirthDay())
                .build();
    }
}
