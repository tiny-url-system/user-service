package com.tinyurl.userservice.controller;

import com.tinyurl.userservice.api.GdprApi;
import com.tinyurl.userservice.model.GdprRequestResponse;
import com.tinyurl.userservice.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GdprController implements GdprApi {

    private final UserService userService;

    public GdprController(UserService userService) {
        this.userService = userService;
    }

    public ResponseEntity<GdprRequestResponse> requestDataExport(String userId) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(userService.requestDataExport(userId));
    }

    public ResponseEntity<GdprRequestResponse> requestErasure(String userId) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(userService.requestErasure(userId));
    }
}
