package ru.auction.javaauction.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ru.auction.javaauction.dto.request.LotRequest;
import ru.auction.javaauction.dto.response.LotResponse;
import ru.auction.javaauction.service.LotService;
import ru.auction.javaauction.service.WebSocketNotificationService;

@RestController
@RequestMapping("/api/lots")
@RequiredArgsConstructor
public class LotController {

    private final LotService lotService;
    private final WebSocketNotificationService webSocketNotificationService;

    @GetMapping
    public List<LotResponse> getAll() {
        return lotService.getAll();
    }

    @GetMapping("/{id}")
    public LotResponse getById(@PathVariable Long id) {
        return lotService.getById(id);
    }

    @PostMapping
    public ResponseEntity<LotResponse> create(@Valid @RequestBody LotRequest request) {
        LotResponse created = lotService.create(request);
        webSocketNotificationService.notifyLotCreated(created);
        return ResponseEntity.status(HttpStatus.CREATED).body(lotService.create(request));
    }

    @PutMapping("/{id}")
    public LotResponse update(@PathVariable Long id, @Valid @RequestBody LotRequest request) {
        LotResponse updated = lotService.update(id, request);
        webSocketNotificationService.notifyLotUpdated(updated);
        return lotService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        lotService.delete(id);
        webSocketNotificationService.notifyLotDeleted(id);
        return ResponseEntity.noContent().build();
    }
}
