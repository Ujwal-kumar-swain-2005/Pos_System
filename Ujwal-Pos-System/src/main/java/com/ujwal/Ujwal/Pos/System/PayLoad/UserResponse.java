package com.ujwal.Ujwal.Pos.System.PayLoad;

import com.ujwal.Ujwal.Pos.System.Entity.User;

import java.time.LocalDateTime;

public class UserResponse {
    private final Long id;
    private final String email;
    private final String fullName;
    private final String phone;
    private final LocalDateTime createdAt;
    private final LocalDateTime lastLogin;

    public UserResponse(User user) {
        this.id = user.getId();
        this.email = user.getEmail();
        this.fullName = user.getFullName();
        this.phone = user.getPhone();
        this.createdAt = user.getCreatedAt();
        this.lastLogin = user.getLastLogin();
    }

    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getFullName() { return fullName; }
    public String getPhone() { return phone; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getLastLogin() { return lastLogin; }
}


