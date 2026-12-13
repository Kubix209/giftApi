package com.example.giftapi.kid;

import com.example.giftapi.kid.model.Kid;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KidRepository extends JpaRepository<Kid, Long> {
}
