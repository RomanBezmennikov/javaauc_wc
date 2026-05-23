package ru.auction.javaauction.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CarBrandRequest {

    @NotBlank(message = "Название бренда обязательно")
    @Size(max = 50, message = "Название бренда не должно превышать 50 символов")
    private String brand;
}
