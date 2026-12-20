package com.example.giftapi.common.exception.dto;

import java.util.List;

public record ValidationExceptionDto(

        List<ViolationInfo> violations
) {
}
