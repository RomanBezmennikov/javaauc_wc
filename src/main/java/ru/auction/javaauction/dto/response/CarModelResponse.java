package ru.auction.javaauction.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CarModelResponse {

    private Long id;
    private String model;
    private Long brandId;
    private String brandName;
}
