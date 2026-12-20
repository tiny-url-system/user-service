package com.tinyurl.userservice.service;

import com.tinyurl.userservice.model.DashboardResponse;
import com.tinyurl.userservice.model.GdprRequestResponse;
import com.tinyurl.userservice.model.LinkSummary;
import com.tinyurl.userservice.model.SignupRequest;
import com.tinyurl.userservice.model.UserProfile;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.time.OffsetDateTime;
import java.util.List;

@Service
public class UserService {

    public UserProfile signup(SignupRequest request) {
        return new UserProfile(
                "user-123",
                request.getName(),
                request.getEmail(),
                OffsetDateTime.parse("2025-01-01T10:00:00Z")
        );
    }

    public UserProfile getProfile(String userId) {
        return new UserProfile(
                userId,
                "Alex Example",
                "alex@example.com",
                OffsetDateTime.parse("2025-01-01T10:00:00Z")
        );
    }

    public GdprRequestResponse requestDataExport(String userId) {
        return new GdprRequestResponse(
                "gdpr-request-123", userId, GdprRequestResponse.RequestTypeEnum.DATA_EXPORT, "accepted",
                "Sample response only; no data export was started."
        );
    }

    public GdprRequestResponse requestErasure(String userId) {
        return new GdprRequestResponse(
                "gdpr-request-124", userId, GdprRequestResponse.RequestTypeEnum.ERASURE, "accepted",
                "Sample response only; no account erasure was started."
        );
    }

    public DashboardResponse getDashboardLinks(String userId) {
        return new DashboardResponse(userId, List.of(
                new LinkSummary(
                        "link-101",
                        URI.create("https://tiny.example/a1b2"),
                        URI.create("https://example.com/articles/system-design"),
                        42L
                ),
                new LinkSummary(
                        "link-102",
                        URI.create("https://tiny.example/c3d4"),
                        URI.create("https://example.com/learn/spring-boot"),
                        18L
                )
        ));
    }
}
