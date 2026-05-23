package ru.auction.javaauction.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.auction.javaauction.model.CarModel;

import java.util.List;

public interface CarModelRepository extends JpaRepository<CarModel, Long> {

    List<CarModel> findByBrandId(Long brandId);

    boolean existsByModelIgnoreCaseAndBrandId(String model, Long brandId);

    boolean existsByModelIgnoreCaseAndBrandIdAndIdNot(String model, Long brandId, Long id);
}
