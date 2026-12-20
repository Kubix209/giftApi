package com.example.giftapi.gift;

import com.example.giftapi.gift.dto.CreateGiftCommand;
import com.example.giftapi.gift.dto.GiftDto;
import com.example.giftapi.gift.dto.UpdateGiftCommand;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/kids/{kidId}/gifts")
public class GiftController {

    private final GiftService giftService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<GiftDto> findAll(@PathVariable Long kidId) {
        return giftService.findAll(kidId);
    }

    @GetMapping("/{giftId}")
    @ResponseStatus(HttpStatus.OK)
    public GiftDto findById(@PathVariable Long kidId,
                            @PathVariable Long giftId) {
        return giftService.findById(kidId, giftId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GiftDto save(@PathVariable Long kidId,
                        @Valid @RequestBody CreateGiftCommand command) {
        return giftService.save(kidId, command);
    }

    @PatchMapping("/{giftId}")
    @ResponseStatus(HttpStatus.OK)
    public GiftDto update(@PathVariable Long kidId,
                          @PathVariable Long giftId,
                          @Valid @RequestBody UpdateGiftCommand command) {
        return giftService.update(kidId, giftId, command);
    }

    @DeleteMapping("/{giftId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long kidId,
                           @PathVariable Long giftId) {
        giftService.deleteById(kidId, giftId);
    }
}