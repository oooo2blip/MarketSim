package com.marketsim.config;

import com.marketsim.entity.Resource;
import com.marketsim.repository.ResourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final ResourceRepository resourceRepository;
    
    @Override
    public void run(String... args) {
        if (resourceRepository.count() == 0) {
            Resource food = new Resource();
            food.setName("粮食");
            food.setSymbol("Food");
            food.setCurrentPrice(BigDecimal.valueOf(100));
            
            Resource energy = new Resource();
            energy.setName("能源");
            energy.setSymbol("Energy");
            energy.setCurrentPrice(BigDecimal.valueOf(100));
            
            Resource metal = new Resource();
            metal.setName("金属");
            metal.setSymbol("Metal");
            metal.setCurrentPrice(BigDecimal.valueOf(100));
            
            resourceRepository.save(food);
            resourceRepository.save(energy);
            resourceRepository.save(metal);
        }
    }
}
