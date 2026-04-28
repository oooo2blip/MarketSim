package com.marketsim.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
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
}
