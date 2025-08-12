package com.connectly.connectly.service;

import org.springframework.stereotype.Service;

import com.connectly.connectly.cache.UserProfileCache;
import com.connectly.connectly.model.UserProfile;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class UserProfileService {

 private static final String CIRCUIT_BREAKER_NAME = "userProfileCB";

 @CircuitBreaker(name = CIRCUIT_BREAKER_NAME, fallbackMethod = "getUserProfileFromCache")
 public UserProfile getUserProfile(String userId) {
     simulateDatabaseCall(userId); // Simulate DB call
     UserProfile profile = new UserProfile(userId, "John Doe", "Loves coding");
     UserProfileCache.put(userId, profile); // Cache fresh data
     return profile;
 }

 public UserProfile getUserProfileFromCache(String userId, Throwable t) {
     UserProfile cached = UserProfileCache.get(userId);
     if (cached != null) return cached;
     return new UserProfile(userId, "Unknown", "Fallback profile");
 }

 private void simulateDatabaseCall(String userId) {
     // Simulate failure or delay
     if (userId.equals("fail")) {
         throw new RuntimeException("Database unreachable");
     }
 }
}

