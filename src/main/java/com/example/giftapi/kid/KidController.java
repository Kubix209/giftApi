package com.example.giftapi.kid;

import com.example.giftapi.gift.GiftService;
import com.example.giftapi.gift.dto.AddGiftCommand;
import com.example.giftapi.gift.dto.GiftDto;
import com.example.giftapi.gift.dto.UpdateGiftCommand;
import com.example.giftapi.kid.dto.CreateKidCommand;
import com.example.giftapi.kid.dto.KidDto;
import com.example.giftapi.kid.dto.UpdateKidCommand;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/kids")
public class KidController {

    private final KidService kidService;
    private final GiftService giftService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK) // default jest ok takze nie dajemy statusow w takiej sytuacji
    public List<KidDto> findAll() {
        return kidService.findAll();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public KidDto findById(@PathVariable Long id) {
        return kidService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public KidDto save(@Valid @RequestBody CreateKidCommand command) {
        return kidService.save(command);
    }

    @PatchMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public KidDto update(@PathVariable Long id,
                         @Valid @RequestBody UpdateKidCommand command) {
        return kidService.update(id, command);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        kidService.deleteById(id);
    }

    @GetMapping("/{id}/gifts")
    public List<GiftDto> findAll(@PathVariable Long id) {
        return giftService.findAll(id);
    }

    @GetMapping("/{id}/gifts/{giftId}")
    public GiftDto findById(@PathVariable Long id,
                            @PathVariable Long giftId) {
        return giftService.findById(id, giftId);
    }

    @PostMapping("/{id}/addGift")
    @ResponseStatus(HttpStatus.CREATED)
    public GiftDto addGift(@PathVariable Long id,
                           @Valid @RequestBody AddGiftCommand command) {
        return giftService.addGift(id, command);
    }

    @PatchMapping("/{id}/gifts/{giftId}")
    public GiftDto update(@PathVariable Long id,
                          @PathVariable Long giftId,
                          @Valid @RequestBody UpdateGiftCommand command) {
        return giftService.update(id, giftId, command);
    }

    @DeleteMapping("/{id}/gifts/{giftId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id,
                           @PathVariable Long giftId) {
        giftService.deleteById(id, giftId);
    }
}
