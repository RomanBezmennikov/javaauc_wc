package ru.auction.javaauction.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import ru.auction.javaauction.dto.request.LotRequest;
import ru.auction.javaauction.dto.response.LotResponse;
import ru.auction.javaauction.exception.ResourceNotFoundException;
import ru.auction.javaauction.model.CarModel;
import ru.auction.javaauction.model.Lot;
import ru.auction.javaauction.model.User;
import ru.auction.javaauction.repository.CarModelRepository;
import ru.auction.javaauction.repository.LotRepository;
import ru.auction.javaauction.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class LotService {

    private final LotRepository lotRepository;
    private final UserRepository userRepository;
    private final CarModelRepository carModelRepository;
    private final WebSocketNotificationService webSocketNotificationService;
    

    @Transactional(readOnly = true)
    public List<LotResponse> getAll() {
        return lotRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public LotResponse getById(Long id) {
        return toResponse(findLot(id));
    }

    @Transactional
    public LotResponse create(LotRequest request) {
        validateDates(request);
        Lot lot = mapToEntity(new Lot(), request);
        Lot savedLot = lotRepository.save(lot);
         LotResponse response = toResponse(savedLot);
        // Отправляем уведомление о новом лоте
        webSocketNotificationService.notifyLotCreated(response);
        return response;
    }

    @Transactional
    public LotResponse update(Long id, LotRequest request) {
        validateDates(request);
        Lot lot = findLot(id);
        mapToEntity(lot, request);
        Lot updatedLot = lotRepository.save(lot);
        LotResponse response = toResponse(updatedLot);
        webSocketNotificationService.notifyLotUpdated(response);
        return response;
    }

    @Transactional
    public void delete(Long id) {
        Lot lot = findLot(id);
        webSocketNotificationService.notifyLotDeleted(id);
        lotRepository.delete(lot);
    }

    private Lot mapToEntity(Lot lot, LotRequest request) {
        User seller = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь не найден: id=" + request.getUserId()));
        CarModel carModel = carModelRepository.findById(request.getCarModelId())
                .orElseThrow(() -> new ResourceNotFoundException("Модель не найдена: id=" + request.getCarModelId()));

        lot.setTitle(request.getTitle().trim());
        lot.setDescription(request.getDescription());
        lot.setYear(request.getYear());
        lot.setVin(request.getVin());
        lot.setMileage(request.getMileage());
        lot.setColor(request.getColor());
        lot.setLocation(request.getLocation());
        lot.setStartPrice(request.getStartPrice());
        lot.setMinBid(request.getMinBid());
        lot.setDateStart(request.getDateStart());
        lot.setDateEnd(request.getDateEnd());
        lot.setSeller(seller);
        lot.setCarModel(carModel);
        return lot;
    }

    private void validateDates(LotRequest request) {
        if (!request.getDateEnd().isAfter(request.getDateStart())) {
            throw new IllegalArgumentException("Дата окончания должна быть позже даты начала");
        }
    }

    private Lot findLot(Long id) {
        return lotRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Лот не найден: id=" + id));
    }

    private LotResponse toResponse(Lot lot) {
    return new LotResponse (
        lot.getId(),
        lot.getTitle(),
        lot.getDescription(),
        lot.getYear(),
        lot.getVin(),
        lot.getMileage(),
        lot.getColor(),
        lot.getLocation(),
        lot.getStartPrice(),
        lot.getMinBid(),
        lot.getDateStart(),
        lot.getDateEnd(),
        lot.getCreatedAt(),
        lot.getSeller().getId(),
        lot.getSeller().getUsername(),
        lot.getCarModel().getId(),
        lot.getCarModel().getModel(),
        lot.getCarModel().getBrand().getId(),
        lot.getCarModel().getBrand().getBrand()
        );       
        
    
    }
}
