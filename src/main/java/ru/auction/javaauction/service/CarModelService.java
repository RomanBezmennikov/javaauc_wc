package ru.auction.javaauction.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.auction.javaauction.dto.request.CarModelRequest;
import ru.auction.javaauction.dto.response.CarModelResponse;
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
public class CarModelService {

    private final CarModelRepository carModelRepository;
    private final CarBrandRepository carBrandRepository;
    private final LotRepository lotRepository;

    @Transactional(readOnly = true)
    public List<CarModelResponse> getAll(Long brandId) {
        List<CarModel> models = brandId == null
                ? carModelRepository.findAll()
                : carModelRepository.findByBrandId(brandId);
        return models.stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public CarModelResponse getById(Long id) {
        return toResponse(findModel(id));
    }

    @Transactional
    public CarModelResponse create(CarModelRequest request) {
        CarBrand brand = findBrand(request.getBrandId());
        validateUniqueModel(request.getModel(), brand.getId(), null);

        CarModel model = CarModel.builder()
                .model(request.getModel().trim())
                .brand(brand)
                .build();
        brand.addModel(model);
        return toResponse(carModelRepository.save(model));
    }

    @Transactional
    public CarModelResponse update(Long id, CarModelRequest request) {
        CarModel model = findModel(id);
        CarBrand brand = findBrand(request.getBrandId());
        validateUniqueModel(request.getModel(), brand.getId(), id);

        model.setModel(request.getModel().trim());
        model.setBrand(brand);
        return toResponse(carModelRepository.save(model));
    }

    @Transactional
    public void delete(Long id) {
        CarModel model = findModel(id);
        if (lotRepository.existsByCarModelId(id)) {
            throw new ResourceConflictException("Нельзя удалить модель: есть связанные лоты");
        }
        carModelRepository.delete(model);
    }

    private void validateUniqueModel(String modelName, Long brandId, Long excludeId) {
        boolean exists = excludeId == null
                ? carModelRepository.existsByModelIgnoreCaseAndBrandId(modelName, brandId)
                : carModelRepository.existsByModelIgnoreCaseAndBrandIdAndIdNot(modelName, brandId, excludeId);
        if (exists) {
            throw new ResourceConflictException("Модель с таким названием уже есть у этого бренда");
        }
    }

    private CarBrand findBrand(Long id) {
        return carBrandRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Бренд не найден: id=" + id));
    }

    private CarModel findModel(Long id) {
        return carModelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Модель не найдена: id=" + id));
    }

    private CarModelResponse toResponse(CarModel model) {
        return new CarModelResponse(
                model.getId(),
                model.getModel(),
                model.getBrand().getId(),
                model.getBrand().getBrand()
        );
    }
}
