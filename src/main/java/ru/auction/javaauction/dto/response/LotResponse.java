package ru.auction.javaauction.dto.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LotResponse {
    private Long id;
    private String title;
    private String description;
    private Integer year;
    private String vin;
    private Integer mileage;
    private String color;
    private String location;
    private Integer startPrice;
    private Integer minBid;
    private LocalDateTime dateStart;
    private LocalDateTime dateEnd;
    private LocalDateTime createdAt;
    private Long userId;
    private String sellerUsername;
    private Long carModelId;
    private String carModelName;
    private Long brandId;
    private String brandName;

}