package com.marketsim.dto;

import java.math.BigDecimal;
import java.util.List;

public class AssetResponse {
    private BigDecimal cash;
    private List<HoldingResponse> holdings;

    public AssetResponse() {
    }

    public AssetResponse(BigDecimal cash, List<HoldingResponse> holdings) {
        this.cash = cash;
        this.holdings = holdings;
    }

    public static AssetResponseBuilder builder() {
        return new AssetResponseBuilder();
    }

    public static class AssetResponseBuilder {
        private BigDecimal cash;
        private List<HoldingResponse> holdings;

        public AssetResponseBuilder cash(BigDecimal cash) {
            this.cash = cash;
            return this;
        }

        public AssetResponseBuilder holdings(List<HoldingResponse> holdings) {
            this.holdings = holdings;
            return this;
        }

        public AssetResponse build() {
            return new AssetResponse(cash, holdings);
        }
    }

    public BigDecimal getCash() {
        return cash;
    }

    public void setCash(BigDecimal cash) {
        this.cash = cash;
    }

    public List<HoldingResponse> getHoldings() {
        return holdings;
    }

    public void setHoldings(List<HoldingResponse> holdings) {
        this.holdings = holdings;
    }
}
