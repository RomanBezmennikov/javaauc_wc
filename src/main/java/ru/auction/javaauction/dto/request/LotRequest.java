package ru.auction.javaauction.dto.request;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class LotRequest {

    @NotBlank(message = "Заголовок обязателен")
    @Size(max = 100, message = "Заголовок не должен превышать 100 символов")
    private String title;

    private String description;

    @Min(value = 1900, message = "Год не может быть меньше 1900")
    @Max(value = 2100, message = "Год указан некорректно")
    private Integer year;

    @Size(max = 50, message = "VIN не должен превышать 50 символов")
    private String vin;

    @Min(value = 0, message = "Пробег не может быть отрицательным")
    private Integer mileage;

    @Size(max = 50, message = "Цвет не должен превышать 50 символов")
    private String color;

    @Size(max = 50, message = "Локация не должна превышать 50 символов")
    private String location;

    @NotNull(message = "Стартовая цена обязательна")
    @Min(value = 1, message = "Стартовая цена должна быть больше 0")
    private Integer startPrice;

    @NotNull(message = "Минимальная ставка обязательна")
    @Min(value = 1, message = "Минимальная ставка должна быть больше 0")
    private Integer minBid;

    @NotNull(message = "Дата начала аукциона обязательна")
    private LocalDateTime dateStart;

    @NotNull(message = "Дата окончания аукциона обязательна")
    private LocalDateTime dateEnd;

    @NotNull(message = "ID продавца обязателен")
    private Long userId;

    @NotNull(message = "ID модели автомобиля обязателен")
    private Long carModelId;
}
