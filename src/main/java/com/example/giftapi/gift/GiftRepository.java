package com.example.giftapi.gift;

import com.example.giftapi.gift.model.Gift;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GiftRepository extends JpaRepository<Gift, Long> {
}
