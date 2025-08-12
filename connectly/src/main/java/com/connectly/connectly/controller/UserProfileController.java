package com.connectly.connectly.controller;

import org.springframework.web.bind.annotation.*;

import com.connectly.connectly.model.UserProfile;
import com.connectly.connectly.service.UserProfileService;

@RestController
@RequestMapping("/api/user")
public class UserProfileController {

 private final UserProfileService service;

 public UserProfileController(UserProfileService service) {
     this.service = service;
 }

 @GetMapping("/{userId}")
 public UserProfile getUser(@PathVariable String userId) {
     return service.getUserProfile(userId);
 }
}
