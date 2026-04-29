package com.marketsim.controller;

import com.marketsim.dto.AssetResponse;
import com.marketsim.dto.HoldingResponse;
import com.marketsim.entity.Holding;
import com.marketsim.entity.User;
import com.marketsim.service.UserService;
import com.marketsim.util.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    private final JwtUtil jwtUtil;
    
    public UserController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }
    
    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        
        try {
            String token = extractToken(authHeader);
            Long userId = jwtUtil.extractUserId(token);
            
            User user = userService.getUserById(userId);
            
            Map<String, Object> result = new HashMap<>();
            result.put("id", user.getId());
            result.put("username", user.getUsername());
            result.put("cash", user.getCash());
            
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            Map<String, Object> result = new HashMap<>();
            result.put("success", false);
            result.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(result);
        }
    }
    
    @GetMapping("/assets")
    public ResponseEntity<?> getAssets(
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        
        try {
            String token = extractToken(authHeader);
            Long userId = jwtUtil.extractUserId(token);
            
            User user = userService.getUserById(userId);
            List<Holding> holdings = userService.getUserHoldings(userId);
            
            List<HoldingResponse> holdingResponses = holdings.stream()
                    .map(h -> HoldingResponse.builder()
                            .resourceId(h.getResource().getId())
                            .resourceName(h.getResource().getName())
                            .resourceSymbol(h.getResource().getSymbol())
                            .quantity(h.getQuantity())
                            .currentPrice(h.getResource().getCurrentPrice())
                            .build())
                    .toList();
            
            AssetResponse response = AssetResponse.builder()
                    .cash(user.getCash())
                    .holdings(holdingResponses)
                    .build();
            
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
