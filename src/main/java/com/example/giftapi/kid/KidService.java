package com.example.giftapi.kid;

import com.example.giftapi.gift.GiftRepository;
import com.example.giftapi.kid.dto.CreateKidCommand;
import com.example.giftapi.kid.dto.KidDto;
import com.example.giftapi.kid.dto.UpdateKidCommand;
import com.example.giftapi.kid.model.Kid;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KidService {

    private final KidRepository kidRepository;
    private final GiftRepository giftRepository;

    @Transactional(readOnly = true)
    public List<KidDto> findAll() {
        return kidRepository.findAll().stream()
                .map(KidDto::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public KidDto findById(Long id) {
        Kid kid = findEntityById(id);
        return KidDto.fromEntity(kid);
    }

    @Transactional
    public KidDto save(CreateKidCommand command) {
        Kid kid = CreateKidCommand.toEntity(command);
        Kid savedKid = kidRepository.save(kid);
        return KidDto.fromEntity(savedKid);
    }

    @Transactional
    public KidDto update(Long id, UpdateKidCommand command) {
        Kid kid = findEntityById(id);
        Kid updatedKid = UpdateKidCommand.updateEntity(command, kid);
        return KidDto.fromEntity(updatedKid);
    }

    @Transactional
    public void deleteById(Long id) {
        Kid kid = findEntityById(id);
        giftRepository.deleteAllByKidId(id);
        kidRepository.deleteById(kid.getId()); // jest cos takiego jak cascade delete i zastosuj to tutaj (parametr cascade w adnotacji okreslajacej relacje)
    }

    private Kid findEntityById(Long id) {
        return kidRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException(
                        "Kid with id " + id + " does not exist"));
    }

}




