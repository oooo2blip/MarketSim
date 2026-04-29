package com.marketsim.dto;

import java.math.BigDecimal;

public class HoldingResponse {
    private Long resourceId;
    private String resourceName;
    private String resourceSymbol;
    private Integer quantity;
    private BigDecimal currentPrice;

    public HoldingResponse() {
    }

    public HoldingResponse(Long resourceId, String resourceName, String resourceSymbol, 
                           Integer quantity, BigDecimal currentPrice) {
        this.resourceId = resourceId;
        this.resourceName = resourceName;
        this.resourceSymbol = resourceSymbol;
        this.quantity = quantity;
        this.currentPrice = currentPrice;
    }

    public static HoldingResponseBuilder builder() {
        return new HoldingResponseBuilder();
    }

    public static class HoldingResponseBuilder {
        private Long resourceId;
        private String resourceName;
        private String resourceSymbol;
        private Integer quantity;
        private BigDecimal currentPrice;

        public HoldingResponseBuilder resourceId(Long resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        public HoldingResponseBuilder resourceName(String resourceName) {
            this.resourceName = resourceName;
            return this;
        }

        public HoldingResponseBuilder resourceSymbol(String resourceSymbol) {
            this.resourceSymbol = resourceSymbol;
            return this;
        }

        public HoldingResponseBuilder quantity(Integer quantity) {
            this.quantity = quantity;
            return this;
        }

        public HoldingResponseBuilder currentPrice(BigDecimal currentPrice) {
            this.currentPrice = currentPrice;
            return this;
        }

        public HoldingResponse build() {
            return new HoldingResponse(resourceId, resourceName, resourceSymbol, quantity, currentPrice);
        }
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

    public String getResourceSymbol() {
        return resourceSymbol;
    }

    public void setResourceSymbol(String resourceSymbol) {
        this.resourceSymbol = resourceSymbol;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(BigDecimal currentPrice) {
        this.currentPrice = currentPrice;
    }
}
