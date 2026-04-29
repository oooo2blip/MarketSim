package com.marketsim.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "resources")
public class Resource {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String name;
    
    @Column(unique = true, nullable = false)
    private String symbol;
    
    @Column(length = 500)
    private String description;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal initialPrice = BigDecimal.valueOf(100);
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal currentPrice = BigDecimal.valueOf(100);
    
    @Column(precision = 10, scale = 2)
    private BigDecimal dailyHigh;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal dailyLow;
    
    @Column(nullable = false)
    private Integer tradeCount = 0;
    
    @Column(nullable = false)
    private Long totalVolume = 0L;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (dailyHigh == null) {
            dailyHigh = currentPrice;
        }
        if (dailyLow == null) {
            dailyLow = currentPrice;
        }
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    public String getPriceChange() {
        if (initialPrice == null || initialPrice.compareTo(BigDecimal.ZERO) == 0) {
            return "0.00%";
        }
        BigDecimal change = currentPrice.subtract(initialPrice);
        BigDecimal percentage = change.divide(initialPrice, 4, BigDecimal.ROUND_HALF_UP)
                .multiply(BigDecimal.valueOf(100));
        return (percentage.compareTo(BigDecimal.ZERO) >= 0 ? "+" : "") 
                + percentage.setScale(2, BigDecimal.ROUND_HALF_UP) + "%";
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getInitialPrice() {
        return initialPrice;
    }

    public void setInitialPrice(BigDecimal initialPrice) {
        this.initialPrice = initialPrice;
    }

    public BigDecimal getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(BigDecimal currentPrice) {
        this.currentPrice = currentPrice;
    }

    public BigDecimal getDailyHigh() {
        return dailyHigh;
    }

    public void setDailyHigh(BigDecimal dailyHigh) {
        this.dailyHigh = dailyHigh;
    }

    public BigDecimal getDailyLow() {
        return dailyLow;
    }

    public void setDailyLow(BigDecimal dailyLow) {
        this.dailyLow = dailyLow;
    }

    public Integer getTradeCount() {
        return tradeCount;
    }

    public void setTradeCount(Integer tradeCount) {
        this.tradeCount = tradeCount;
    }

    public Long getTotalVolume() {
        return totalVolume;
    }

    public void setTotalVolume(Long totalVolume) {
        this.totalVolume = totalVolume;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
