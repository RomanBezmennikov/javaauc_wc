package ru.auction.javaauction.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.auction.javaauction.model.CarBrand;

import java.util.Optional;

public interface CarBrandRepository extends JpaRepository<CarBrand, Long> {

    boolean existsByBrandIgnoreCase(String brand);

    Optional<CarBrand> findByBrandIgnoreCase(String brand);

    boolean existsByBrandIgnoreCaseAndIdNot(String brand, Long id);
}
