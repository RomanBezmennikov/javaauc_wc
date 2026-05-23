package ru.auction.javaauction.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.auction.javaauction.dto.request.CarBrandRequest;
import ru.auction.javaauction.dto.response.CarBrandResponse;
import ru.auction.javaauction.service.CarBrandService;

import java.util.List;

@RestController
@RequestMapping("/api/brands")
@RequiredArgsConstructor
public class CarBrandController {

    private final CarBrandService carBrandService;

    @GetMapping
    public List<CarBrandResponse> getAll() {
        return carBrandService.getAll();
    }

    @GetMapping("/{id}")
    public CarBrandResponse getById(@PathVariable Long id) {
        return carBrandService.getById(id);
    }

    @PostMapping
    public ResponseEntity<CarBrandResponse> create(@Valid @RequestBody CarBrandRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(carBrandService.create(request));
    }

    @PutMapping("/{id}")
    public CarBrandResponse update(@PathVariable Long id, @Valid @RequestBody CarBrandRequest request) {
        return carBrandService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        carBrandService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
