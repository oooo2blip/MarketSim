package com.marketsim.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "initial")
public class InitialCashProperties {
    private Double cash = 10000.0;
}
