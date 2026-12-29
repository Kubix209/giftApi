package com.example.giftapi.gift;

import com.example.giftapi.gift.dto.AddGiftCommand;
import com.example.giftapi.gift.dto.GiftDto;
import com.example.giftapi.gift.dto.UpdateGiftCommand;
import com.example.giftapi.gift.model.Gift;
import com.example.giftapi.kid.KidRepository;
import com.example.giftapi.kid.model.Kid;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GiftService {

    private final GiftRepository giftRepository;
    private final KidRepository kidRepository;

    @Transactional(readOnly = true)
    public List<GiftDto> findAll(Long kidId) {
        findKidById(kidId);

        return giftRepository.findAllByKidId(kidId).stream()
                .map(GiftDto::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public GiftDto findById(Long kidId, Long giftId) {
        Gift gift = findEntityById(kidId, giftId);
        return GiftDto.fromEntity(gift);
    }

    @Transactional
    public GiftDto addGift(Long kidId, AddGiftCommand command) {
        Kid kid = kidRepository.findWithLockById(kidId).orElseThrow(() -> new EntityNotFoundException(
                "Kid with id " + kidId + " does not exist"));

        if (giftRepository.countByKidId(kidId) >= 3) {
            throw new IllegalStateException("Kid already has 3 gifts");
        }// aspekt gubienia danych z blokadami popczytaj przy duzym natezeniu danych jaka jest roznica w uzyciu tych blokad i ktora zn ich jest podatna na gubienie danych
        // skonsultuj to z chatem i ciekawe czy powie tak jak adi pessimistic -> optimistic
        Gift gift = AddGiftCommand.toEntity(command, kid);
        Gift savedGift = giftRepository.save(gift);

        return GiftDto.fromEntity(savedGift);
    }

    @Transactional
    public GiftDto update(Long kidId, Long giftId, UpdateGiftCommand command) {
        Gift gift = findEntityById(kidId, giftId);
        Gift updatedGift = UpdateGiftCommand.updateEntity(command, gift);

        return GiftDto.fromEntity(updatedGift);
    }

    @Transactional
    public void deleteById(Long kidId, Long giftId) {
        Gift gift = findEntityById(kidId, giftId);
        giftRepository.delete(gift);
    }

    private Kid findKidById(Long kidId) {
        return kidRepository.findById(kidId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Kid with id " + kidId + " does not exist"));
    }

    private Gift findEntityById(Long kidId, Long giftId) {
        return giftRepository.findByIdAndKidId(giftId, kidId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Gift with id " + giftId + " for kid with id " + kidId + " does not exist"));
    }
}