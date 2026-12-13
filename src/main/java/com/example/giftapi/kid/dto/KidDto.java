package com.example.giftapi.kid.dto;


import java.time.LocalDate;


public record KidDto(
        Long id,
        String firstName,
        String lastName,
        LocalDate birthDay
) {
}

//controllery i serwisy
//mappery
//endpointy - find by id / find all / zwracanie wszystkich prez
