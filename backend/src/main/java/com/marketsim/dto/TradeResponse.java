package com.marketsim.dto;

import java.math.BigDecimal;

public class TradeResponse {
    private boolean success;
    private String message;
    private Long resourceId;
    private String resourceName;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal totalCost;
    private BigDecimal remainingCash;

    public TradeResponse() {
    }

    public TradeResponse(boolean success, String message, Long resourceId, String resourceName, 
                         Integer quantity, BigDecimal price, BigDecimal totalCost, BigDecimal remainingCash) {
        this.success = success;
        this.message = message;
        this.resourceId = resourceId;
        this.resourceName = resourceName;
        this.quantity = quantity;
        this.price = price;
        this.totalCost = totalCost;
        this.remainingCash = remainingCash;
    }

    public static TradeResponseBuilder builder() {
        return new TradeResponseBuilder();
    }

    public static class TradeResponseBuilder {
        private boolean success;
        private String message;
        private Long resourceId;
        private String resourceName;
        private Integer quantity;
        private BigDecimal price;
        private BigDecimal totalCost;
        private BigDecimal remainingCash;

        public TradeResponseBuilder success(boolean success) {
            this.success = success;
            return this;
        }

        public TradeResponseBuilder message(String message) {
            this.message = message;
            return this;
        }

        public TradeResponseBuilder resourceId(Long resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        public TradeResponseBuilder resourceName(String resourceName) {
            this.resourceName = resourceName;
            return this;
        }

        public TradeResponseBuilder quantity(Integer quantity) {
            this.quantity = quantity;
            return this;
        }

        public TradeResponseBuilder price(BigDecimal price) {
            this.price = price;
            return this;
        }

        public TradeResponseBuilder totalCost(BigDecimal totalCost) {
            this.totalCost = totalCost;
            return this;
        }

        public TradeResponseBuilder remainingCash(BigDecimal remainingCash) {
            this.remainingCash = remainingCash;
            return this;
        }

        public TradeResponse build() {
            return new TradeResponse(success, message, resourceId, resourceName, 
                                     quantity, price, totalCost, remainingCash);
        }
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Long getResourceId() {
        return resourceId;
    }

    public void setResourceId(Long resourceId) {
        this.resourceId = resourceId;
    }

    public String getResourceName() {
        return resourceName;
    }

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
    }

    public BigDecimal getRemainingCash() {
        return remainingCash;
    }

    public void setRemainingCash(BigDecimal remainingCash) {
        this.remainingCash = remainingCash;
    }
}
