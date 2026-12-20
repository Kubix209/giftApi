package com.example.giftapi.gift.dto;

import com.example.giftapi.gift.model.Gift;
import lombok.Builder;

@Builder
public record GiftDto(
        Long id,
        String name,
        double price
) {
    public static GiftDto fromEntity(Gift gift) {
        return GiftDto.builder()
                .id(gift.getId())
                .name(gift.getName())
                .price(gift.getPrice())
                .build();
    }
}
