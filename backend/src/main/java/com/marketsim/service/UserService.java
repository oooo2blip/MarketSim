package com.marketsim.service;

import com.marketsim.entity.Holding;
import com.marketsim.entity.User;
import com.marketsim.repository.HoldingRepository;
import com.marketsim.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final HoldingRepository holdingRepository;
    
    public UserService(UserRepository userRepository, HoldingRepository holdingRepository) {
        this.userRepository = userRepository;
        this.holdingRepository = holdingRepository;
    }
    
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
    }
    
    public List<Holding> getUserHoldings(Long userId) {
        return holdingRepository.findByUserId(userId);
    }
}
