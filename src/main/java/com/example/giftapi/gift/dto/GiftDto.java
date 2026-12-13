package com.example.giftapi.gift.dto;

import com.example.giftapi.kid.model.Kid;

public record GiftDto(
        Long id,
        String name,
        double price
) {
}
