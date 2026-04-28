package com.marketsim.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class TradeRequest {
    private Long resourceId;
    private Integer quantity;
}
