package com.marketsim.dto;

import java.math.BigDecimal;

public class TradeRequest {
    private Long resourceId;
    private Integer quantity;

    public Long getResourceId() {
        return resourceId;
    }

    public void setResourceId(Long resourceId) {
        this.resourceId = resourceId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
