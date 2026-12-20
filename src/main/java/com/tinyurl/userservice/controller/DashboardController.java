package com.tinyurl.userservice.controller;

import com.tinyurl.userservice.api.DashboardApi;
import com.tinyurl.userservice.model.DashboardResponse;
import com.tinyurl.userservice.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DashboardController implements DashboardApi {

    private final UserService userService;

    public DashboardController(UserService userService) {
        this.userService = userService;
    }

    public ResponseEntity<DashboardResponse> getDashboardLinks(String userId) {
        return ResponseEntity.ok(userService.getDashboardLinks(userId));
    }
}
