package com.connectly.connectly.cache;

import java.util.concurrent.ConcurrentHashMap;

import com.connectly.connectly.model.UserProfile;

public class UserProfileCache {
 private static final ConcurrentHashMap<String, UserProfile> cache = new ConcurrentHashMap<>();

 public static void put(String userId, UserProfile profile) {
     cache.put(userId, profile);
 }

 public static UserProfile get(String userId) {
     return cache.get(userId);
 }
}
