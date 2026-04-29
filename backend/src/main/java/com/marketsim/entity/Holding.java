package com.marketsim.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "holdings", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"user_id", "resource_id"})
})
public class Holding {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "resource_id", nullable = false)
    private Resource resource;
    
    @Column(nullable = false)
    private Integer quantity = 0;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalCost = BigDecimal.ZERO;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal avgCostPrice;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal lastBuyPrice;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal lastSellPrice;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal realizedProfit = BigDecimal.ZERO;
    
    private LocalDateTime lastTradeTime;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    public void addQuantity(int addQuantity, BigDecimal price) {
        if (this.quantity == null) {
            this.quantity = 0;
        }
        if (this.totalCost == null) {
            this.totalCost = BigDecimal.ZERO;
        }
        
        BigDecimal addCost = price.multiply(BigDecimal.valueOf(addQuantity));
        this.totalCost = this.totalCost.add(addCost);
        this.quantity += addQuantity;
        
        if (this.quantity > 0) {
            this.avgCostPrice = this.totalCost.divide(
                BigDecimal.valueOf(this.quantity), 
                2, 
                BigDecimal.ROUND_HALF_UP
            );
        }
        
        this.lastBuyPrice = price;
        this.lastTradeTime = LocalDateTime.now();
    }
    
    public void removeQuantity(int removeQuantity, BigDecimal price) {
        if (this.quantity == null || this.quantity < removeQuantity) {
            return;
        }
        
        BigDecimal removeCost = this.avgCostPrice != null 
            ? this.avgCostPrice.multiply(BigDecimal.valueOf(removeQuantity))
            : price.multiply(BigDecimal.valueOf(removeQuantity));
        
        BigDecimal sellRevenue = price.multiply(BigDecimal.valueOf(removeQuantity));
        BigDecimal profit = sellRevenue.subtract(removeCost);
        
        if (this.realizedProfit == null) {
            this.realizedProfit = BigDecimal.ZERO;
        }
        this.realizedProfit = this.realizedProfit.add(profit);
        
        this.totalCost = this.totalCost.subtract(removeCost);
        this.quantity -= removeQuantity;
        
        this.lastSellPrice = price;
        this.lastTradeTime = LocalDateTime.now();
    }
    
    public BigDecimal getUnrealizedProfit() {
        if (this.resource == null || this.quantity == null || this.quantity <= 0) {
            return BigDecimal.ZERO;
        }
        BigDecimal currentValue = this.resource.getCurrentPrice()
            .multiply(BigDecimal.valueOf(this.quantity));
        BigDecimal cost = this.totalCost != null ? this.totalCost : BigDecimal.ZERO;
        return currentValue.subtract(cost);
    }
    
    public String getUnrealizedProfitPercent() {
        if (this.totalCost == null || this.totalCost.compareTo(BigDecimal.ZERO) == 0) {
            return "0.00%";
        }
        BigDecimal currentValue = this.resource != null 
            ? this.resource.getCurrentPrice().multiply(BigDecimal.valueOf(this.quantity))
            : BigDecimal.ZERO;
        BigDecimal profit = currentValue.subtract(this.totalCost);
        BigDecimal percentage = profit.divide(this.totalCost, 4, BigDecimal.ROUND_HALF_UP)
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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Resource getResource() {
        return resource;
    }

    public void setResource(Resource resource) {
        this.resource = resource;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
    }

    public BigDecimal getAvgCostPrice() {
        return avgCostPrice;
    }

    public void setAvgCostPrice(BigDecimal avgCostPrice) {
        this.avgCostPrice = avgCostPrice;
    }

    public BigDecimal getLastBuyPrice() {
        return lastBuyPrice;
    }

    public void setLastBuyPrice(BigDecimal lastBuyPrice) {
        this.lastBuyPrice = lastBuyPrice;
    }

    public BigDecimal getLastSellPrice() {
        return lastSellPrice;
    }

    public void setLastSellPrice(BigDecimal lastSellPrice) {
        this.lastSellPrice = lastSellPrice;
    }

    public BigDecimal getRealizedProfit() {
        return realizedProfit;
    }

    public void setRealizedProfit(BigDecimal realizedProfit) {
        this.realizedProfit = realizedProfit;
    }

    public LocalDateTime getLastTradeTime() {
        return lastTradeTime;
    }

    public void setLastTradeTime(LocalDateTime lastTradeTime) {
        this.lastTradeTime = lastTradeTime;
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
