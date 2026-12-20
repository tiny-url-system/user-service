package com.tinyurl.userservice.controller;

import com.tinyurl.userservice.api.UserApi;
import com.tinyurl.userservice.model.SignupRequest;
import com.tinyurl.userservice.model.UserProfile;
import com.tinyurl.userservice.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController implements UserApi {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    public ResponseEntity<UserProfile> signupUser(SignupRequest signupRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.signup(signupRequest));
    }

    public ResponseEntity<UserProfile> getUserProfile(String userId) {
        return ResponseEntity.ok(userService.getProfile(userId));
    }
}
