package com.example.giftapi.kid;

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

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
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
}
