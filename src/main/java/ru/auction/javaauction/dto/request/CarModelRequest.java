package ru.auction.javaauction.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CarModelRequest {

    @NotBlank(message = "Название модели обязательно")
    @Size(max = 50, message = "Название модели не должно превышать 50 символов")
    private String model;

    @NotNull(message = "ID бренда обязателен")
    private Long brandId;
}
