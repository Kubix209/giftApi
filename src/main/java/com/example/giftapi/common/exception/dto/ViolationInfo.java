package com.example.giftapi.common.exception.dto;

public record ViolationInfo(

        String field,
        String message
) {
}
