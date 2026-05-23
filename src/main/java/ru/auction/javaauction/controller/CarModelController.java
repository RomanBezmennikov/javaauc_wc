package ru.auction.javaauction.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.auction.javaauction.dto.request.CarModelRequest;
import ru.auction.javaauction.dto.response.CarModelResponse;
import ru.auction.javaauction.service.CarModelService;

import java.util.List;

@RestController
@RequestMapping("/api/models")
@RequiredArgsConstructor
public class CarModelController {

    private final CarModelService carModelService;

    @GetMapping
    public List<CarModelResponse> getAll(@RequestParam(required = false) Long brandId) {
        return carModelService.getAll(brandId);
    }

    @GetMapping("/{id}")
    public CarModelResponse getById(@PathVariable Long id) {
        return carModelService.getById(id);
    }

    @PostMapping
    public ResponseEntity<CarModelResponse> create(@Valid @RequestBody CarModelRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(carModelService.create(request));
    }

    @PutMapping("/{id}")
    public CarModelResponse update(@PathVariable Long id, @Valid @RequestBody CarModelRequest request) {
        return carModelService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        carModelService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
