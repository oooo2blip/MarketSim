package com.marketsim.config;

import com.marketsim.entity.Resource;
import com.marketsim.repository.ResourceRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {
    
    private final ResourceRepository resourceRepository;
    
    public DataInitializer(ResourceRepository resourceRepository) {
        this.resourceRepository = resourceRepository;
    }
    
    @Override
    public void run(String... args) {
        if (resourceRepository.count() == 0) {
            Resource food = new Resource();
            food.setName("粮食");
            food.setSymbol("Food");
            food.setInitialPrice(BigDecimal.valueOf(100));
            food.setCurrentPrice(BigDecimal.valueOf(100));
            food.setDescription("粮食是人类生存的基本必需品，包括小麦、大米、玉米等农产品。作为市场中的基础资源，粮食价格受供需关系影响显著。");
            
            Resource energy = new Resource();
            energy.setName("能源");
            energy.setSymbol("Energy");
            energy.setInitialPrice(BigDecimal.valueOf(100));
            energy.setCurrentPrice(BigDecimal.valueOf(100));
            energy.setDescription("能源资源包括石油、天然气、煤炭等，是工业生产和现代社会运行的核心动力来源。能源价格波动直接影响全球经济。");
            
            Resource metal = new Resource();
            metal.setName("金属");
            metal.setSymbol("Metal");
            metal.setInitialPrice(BigDecimal.valueOf(100));
            metal.setCurrentPrice(BigDecimal.valueOf(100));
            metal.setDescription("金属资源包括黄金、白银、铜、铁等，广泛应用于制造业、建筑业和投资领域。金属兼具实用价值和投资价值。");
            
            resourceRepository.save(food);
            resourceRepository.save(energy);
            resourceRepository.save(metal);
        }
    }
}
