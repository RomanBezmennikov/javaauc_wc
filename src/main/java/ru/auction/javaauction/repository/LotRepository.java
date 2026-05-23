package ru.auction.javaauction.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.auction.javaauction.model.Lot;

public interface LotRepository extends JpaRepository<Lot, Long> {

    boolean existsByCarModelId(Long carModelId);
}
