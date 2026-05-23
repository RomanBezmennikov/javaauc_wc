package ru.auction.javaauction.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import ru.auction.javaauction.dto.LotPayLoad;
import ru.auction.javaauction.dto.response.LotResponse;

@Service
public class WebSocketNotificationService {

    private final SimpMessagingTemplate messagingTemplate;

    @Autowired
    public WebSocketNotificationService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    // Отправка при создании нового лота, изменении, удалении
    public void notifyLotCreated(LotResponse lot) {
        LotPayLoad payload = convertToPayload(lot);
        messagingTemplate.convertAndSend("/topic/lots/new", payload);
    }

    public void notifyLotUpdated(LotResponse lot) {
        LotPayLoad payload = convertToPayload(lot);
        messagingTemplate.convertAndSend("/topic/lots/update", payload);
    }

    public void notifyLotDeleted(Long lotId) {
        messagingTemplate.convertAndSend("/topic/lots/delete", lotId);
    }

    // Чтоб лишние данные не передавать юзеру
    private LotPayLoad convertToPayload(LotResponse lot) {
        LotPayLoad payload = new LotPayLoad();
        payload.setId(lot.getId());
        payload.setTitle(lot.getTitle());
        payload.setDescription(lot.getDescription());
        payload.setStartPrice(lot.getStartPrice());
        payload.setMinBid(lot.getMinBid());
        payload.setMileage(lot.getMileage());
        payload.setYear(lot.getYear());
        payload.setColor(lot.getColor());
        payload.setLocation(lot.getLocation());  
        payload.setVin(lot.getVin());
        payload.setDateEnd(lot.getDateEnd());
        payload.setCreatedAt(lot.getCreatedAt());
        payload.setSellerUsername(lot.getSellerUsername()); 
        payload.setBrand(lot.getBrandName());
        payload.setModel(lot.getCarModelName());
        return payload;
    }
}