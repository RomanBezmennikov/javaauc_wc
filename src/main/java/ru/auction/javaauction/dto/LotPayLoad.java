package ru.auction.javaauction.dto;

import java.time.LocalDateTime;

/**
 * DTO для передачи информации о лоте через WebSocket.
 * Содержит только те поля, которые нужны клиенту.
 */
public class LotPayLoad {
    private Long id;
    private String title;
    private String description;
    private Integer startPrice;
    private Integer minBid;
    private Integer currentBid;       
    private Integer mileage;
    private Integer year;
    private String color;
    private String location;
    private String vin;
    private LocalDateTime dateEnd;
    private LocalDateTime createdAt;
    private String sellerUsername;
    private String brand;               
    private String model;               

    public LotPayLoad() {
    }

    public LotPayLoad(Long id, String title, String description,
                      Integer startPrice, Integer minBid, Integer currentBid,
                      Integer mileage, Integer year, String color, String location,
                      String vin, LocalDateTime dateEnd, LocalDateTime createdAt,
                      String sellerUsername, String brand, String model) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.startPrice = startPrice;
        this.minBid = minBid;
        this.currentBid = currentBid;
        this.mileage = mileage;
        this.year = year;
        this.color = color;
        this.location = location;
        this.vin = vin;
        this.dateEnd = dateEnd;
        this.createdAt = createdAt;
        this.sellerUsername = sellerUsername;
        this.brand = brand;
        this.model = model;
    }

    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getStartPrice() {
        return startPrice;
    }

    public void setStartPrice(Integer startPrice) {
        this.startPrice = startPrice;
    }

    public Integer getMinBid() {
        return minBid;
    }

    public void setMinBid(Integer minBid) {
        this.minBid = minBid;
    }

    public Integer getCurrentBid() {
        return currentBid;
    }

    public void setCurrentBid(Integer currentBid) {
        this.currentBid = currentBid;
    }

    public Integer getMileage() {
        return mileage;
    }

    public void setMileage(Integer mileage) {
        this.mileage = mileage;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getVin() {
        return vin;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }

    public LocalDateTime getDateEnd() {
        return dateEnd;
    }

    public void setDateEnd(LocalDateTime dateEnd) {
        this.dateEnd = dateEnd;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getSellerUsername() {
        return sellerUsername;
    }

    public void setSellerUsername(String sellerUsername) {
        this.sellerUsername = sellerUsername;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

}