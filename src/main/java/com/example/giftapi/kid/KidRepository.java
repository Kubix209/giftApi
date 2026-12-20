package com.example.giftapi.kid;

import com.example.giftapi.kid.model.Kid;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.Optional;

public interface KidRepository extends JpaRepository<Kid, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Kid> findWithLockById(Long id);
}
