package com.marketsim.service;

import com.marketsim.dto.TradeRequest;
import com.marketsim.dto.TradeResponse;
import com.marketsim.entity.Holding;
import com.marketsim.entity.Resource;
import com.marketsim.entity.User;
import com.marketsim.repository.HoldingRepository;
import com.marketsim.repository.ResourceRepository;
import com.marketsim.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.Optional;

@Service
public class TradeService {
    private final UserRepository userRepository;
    private final ResourceRepository resourceRepository;
    private final HoldingRepository holdingRepository;
    
    public TradeService(UserRepository userRepository, ResourceRepository resourceRepository, HoldingRepository holdingRepository) {
        this.userRepository = userRepository;
        this.resourceRepository = resourceRepository;
        this.holdingRepository = holdingRepository;
    }
    
    @Transactional
    public TradeResponse buy(Long userId, TradeRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        
        Resource resource = resourceRepository.findById(request.getResourceId())
                .orElseThrow(() -> new RuntimeException("资源不存在"));
        
        int quantity = request.getQuantity();
        if (quantity <= 0) {
            throw new RuntimeException("购买数量必须大于0");
        }
        
        BigDecimal buyPrice = resource.getCurrentPrice();
        BigDecimal totalCost = buyPrice.multiply(BigDecimal.valueOf(quantity));
        
        if (user.getCash().compareTo(totalCost) < 0) {
            throw new RuntimeException("余额不足");
        }
        
        user.setCash(user.getCash().subtract(totalCost));
        userRepository.save(user);
        
        Optional<Holding> existingHolding = holdingRepository.findByUserIdAndResourceId(userId, resource.getId());
        Holding holding;
        
        if (existingHolding.isPresent()) {
            holding = existingHolding.get();
            holding.addQuantity(quantity, buyPrice);
        } else {
            holding = new Holding();
            holding.setUser(user);
            holding.setResource(resource);
            holding.addQuantity(quantity, buyPrice);
        }
        
        holdingRepository.save(holding);
        
        BigDecimal newPrice = resource.getCurrentPrice().add(BigDecimal.ONE);
        resource.setCurrentPrice(newPrice);
        resource.setTradeCount(resource.getTradeCount() + 1);
        resource.setTotalVolume(resource.getTotalVolume() + quantity);
        
        if (resource.getDailyHigh() == null || newPrice.compareTo(resource.getDailyHigh()) > 0) {
            resource.setDailyHigh(newPrice);
        }
        
        resourceRepository.save(resource);
        
        return TradeResponse.builder()
                .success(true)
                .message("购买成功")
                .resourceId(resource.getId())
                .resourceName(resource.getName())
                .quantity(quantity)
                .price(newPrice)
                .totalCost(totalCost)
                .remainingCash(user.getCash())
                .build();
    }
    
    @Transactional
    public TradeResponse sell(Long userId, TradeRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        
        Resource resource = resourceRepository.findById(request.getResourceId())
                .orElseThrow(() -> new RuntimeException("资源不存在"));
        
        int quantity = request.getQuantity();
        if (quantity <= 0) {
            throw new RuntimeException("卖出数量必须大于0");
        }
        
        Holding holding = holdingRepository.findByUserIdAndResourceId(userId, resource.getId())
                .orElseThrow(() -> new RuntimeException("没有该资源的持仓"));
        
        if (holding.getQuantity() < quantity) {
            throw new RuntimeException("持仓数量不足");
        }
        
        BigDecimal sellPrice = resource.getCurrentPrice();
        BigDecimal totalRevenue = sellPrice.multiply(BigDecimal.valueOf(quantity));
        
        user.setCash(user.getCash().add(totalRevenue));
        userRepository.save(user);
        
        holding.removeQuantity(quantity, sellPrice);
        
        if (holding.getQuantity() <= 0) {
            holdingRepository.delete(holding);
        } else {
            holdingRepository.save(holding);
        }
        
        BigDecimal newPrice = resource.getCurrentPrice().subtract(BigDecimal.ONE);
        if (newPrice.compareTo(BigDecimal.ONE) < 0) {
            newPrice = BigDecimal.ONE;
        }
        
        resource.setCurrentPrice(newPrice);
        resource.setTradeCount(resource.getTradeCount() + 1);
        resource.setTotalVolume(resource.getTotalVolume() + quantity);
        
        if (resource.getDailyLow() == null || newPrice.compareTo(resource.getDailyLow()) < 0) {
            resource.setDailyLow(newPrice);
        }
        
        resourceRepository.save(resource);
        
        return TradeResponse.builder()
                .success(true)
                .message("卖出成功")
                .resourceId(resource.getId())
                .resourceName(resource.getName())
                .quantity(quantity)
                .price(newPrice)
                .totalCost(totalRevenue)
                .remainingCash(user.getCash())
                .build();
    }
}
