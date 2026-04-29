package com.marketsim.dto;

import java.math.BigDecimal;

public class LoginResponse {
    private String token;
    private Long userId;
    private String username;
    private BigDecimal cash;

    public LoginResponse() {
    }

    public LoginResponse(String token, Long userId, String username, BigDecimal cash) {
        this.token = token;
        this.userId = userId;
        this.username = username;
        this.cash = cash;
    }

    public static LoginResponseBuilder builder() {
        return new LoginResponseBuilder();
    }

    public static class LoginResponseBuilder {
        private String token;
        private Long userId;
        private String username;
        private BigDecimal cash;

        public LoginResponseBuilder token(String token) {
            this.token = token;
            return this;
        }

        public LoginResponseBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public LoginResponseBuilder username(String username) {
            this.username = username;
            return this;
        }

        public LoginResponseBuilder cash(BigDecimal cash) {
            this.cash = cash;
            return this;
        }

        public LoginResponse build() {
            return new LoginResponse(token, userId, username, cash);
        }
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public BigDecimal getCash() {
        return cash;
    }

    public void setCash(BigDecimal cash) {
        this.cash = cash;
    }
}
