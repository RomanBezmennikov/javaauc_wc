package ru.auction.javaauction.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.auction.javaauction.dto.request.CarBrandRequest;
import ru.auction.javaauction.dto.response.CarBrandResponse;
import ru.auction.javaauction.exception.ResourceConflictException;
import ru.auction.javaauction.exception.ResourceNotFoundException;
import ru.auction.javaauction.model.CarBrand;
import ru.auction.javaauction.model.CarModel;
import ru.auction.javaauction.repository.CarBrandRepository;
import ru.auction.javaauction.repository.CarModelRepository;
import ru.auction.javaauction.repository.LotRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarBrandService {

    private final CarBrandRepository carBrandRepository;
    private final CarModelRepository carModelRepository;
    private final LotRepository lotRepository;

    @Transactional(readOnly = true)
    public List<CarBrandResponse> getAll() {
        return carBrandRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public CarBrandResponse getById(Long id) {
        return toResponse(findBrand(id));
    }

    @Transactional
    public CarBrandResponse create(CarBrandRequest request) {
        if (carBrandRepository.existsByBrandIgnoreCase(request.getBrand())) {
            throw new ResourceConflictException("Бренд с таким названием уже существует");
        }
        CarBrand brand = CarBrand.builder()
                .brand(request.getBrand().trim())
                .build();
        return toResponse(carBrandRepository.save(brand));
    }

    @Transactional
    public CarBrandResponse update(Long id, CarBrandRequest request) {
        CarBrand brand = findBrand(id);
        if (carBrandRepository.existsByBrandIgnoreCaseAndIdNot(request.getBrand(), id)) {
            throw new ResourceConflictException("Бренд с таким названием уже существует");
        }
        brand.setBrand(request.getBrand().trim());
        return toResponse(carBrandRepository.save(brand));
    }

    @Transactional
    public void delete(Long id) {
        CarBrand brand = findBrand(id);
        for (CarModel model : carModelRepository.findByBrandId(id)) {
            if (lotRepository.existsByCarModelId(model.getId())) {
                throw new ResourceConflictException(
                        "Нельзя удалить бренд: у его моделей есть связанные лоты"
                );
            }
        }
        carBrandRepository.delete(brand);
    }

    private CarBrand findBrand(Long id) {
        return carBrandRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Бренд не найден: id=" + id));
    }

    private CarBrandResponse toResponse(CarBrand brand) {
        return new CarBrandResponse(brand.getId(), brand.getBrand());
    }
}
