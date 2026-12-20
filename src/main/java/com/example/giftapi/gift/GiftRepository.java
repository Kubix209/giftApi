package com.example.giftapi.gift;

import com.example.giftapi.gift.model.Gift;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GiftRepository extends JpaRepository<Gift, Long> {

    void deleteAllByKidId(Long KidId);

    List<Gift> findAllByKidId(Long kidId);

    Optional<Gift> findByIdAndKidId(Long giftId, Long kidId);

    long countByKidId(Long kidId);
}
