package com.example.giftapi.common;

import com.example.giftapi.common.exception.dto.ExceptionDto;
import com.example.giftapi.common.exception.dto.ValidationExceptionDto;
import com.example.giftapi.common.exception.dto.ViolationInfo;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ValidationExceptionDto handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        List<ViolationInfo> violations = e.getBindingResult().getFieldErrors().stream()
                .map(fieldError -> new ViolationInfo(fieldError.getField(), fieldError.getDefaultMessage()))
                .toList();
        return new ValidationExceptionDto(violations);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ExceptionDto handleEntityNotFoundException(EntityNotFoundException e) {
        return new ExceptionDto(e.getMessage());
    }
}
