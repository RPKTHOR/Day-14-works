package com.connectly.connectly.model;


public class UserProfile {
 private String userId;
 private String name;
 private String bio;

 public UserProfile(String userId, String name, String bio) {
     this.userId = userId;
     this.name = name;
     this.bio = bio;
 }

 public UserProfile() {}

 public String getUserId() {
	return userId;
 }

 public void setUserId(String userId) {
	this.userId = userId;
 }

 public String getName() {
	return name;
 }

 public void setName(String name) {
	this.name = name;
 }

 public String getBio() {
	return bio;
 }

 public void setBio(String bio) {
	this.bio = bio;
 }
 
 

 // Getters and setters
}
