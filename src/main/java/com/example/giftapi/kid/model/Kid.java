package com.example.giftapi.kid.model;

import com.example.giftapi.gift.model.Gift;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Kid {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // popraw test
    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate birthDay;
    @OneToMany(mappedBy = "kid")
    private Set<Gift> gift;
}
