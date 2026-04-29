package com.marketsim.controller;

import com.marketsim.dto.TradeRequest;
import com.marketsim.dto.TradeResponse;
import com.marketsim.entity.Resource;
import com.marketsim.service.ResourceService;
import com.marketsim.service.TradeService;
import com.marketsim.util.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/market")
public class MarketController {
    private final ResourceService resourceService;
    private final TradeService tradeService;
    private final JwtUtil jwtUtil;
    
    public MarketController(ResourceService resourceService, TradeService tradeService, JwtUtil jwtUtil) {
        this.resourceService = resourceService;
        this.tradeService = tradeService;
        this.jwtUtil = jwtUtil;
    }
    
    @GetMapping("/resources")
    public ResponseEntity<List<Resource>> getResources() {
        List<Resource> resources = resourceService.getAllResources();
        return ResponseEntity.ok(resources);
    }
    
    @PostMapping("/buy")
    public ResponseEntity<?> buy(
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @RequestBody TradeRequest request) {
        
        try {
            String token = extractToken(authHeader);
            Long userId = jwtUtil.extractUserId(token);
            
            TradeResponse response = tradeService.buy(userId, request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, Object> result = new HashMap<>();
            result.put("success", false);
            result.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(result);
        }
    }
    
    @PostMapping("/sell")
    public ResponseEntity<?> sell(
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @RequestBody TradeRequest request) {
        
        try {
            String token = extractToken(authHeader);
            Long userId = jwtUtil.extractUserId(token);
            
            TradeResponse response = tradeService.sell(userId, request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, Object> result = new HashMap<>();
            result.put("success", false);
            result.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(result);
        }
    }
    
    private String extractToken(String authHeader) {
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7);
        }
        throw new RuntimeException("无效的认证令牌");
    }
}
