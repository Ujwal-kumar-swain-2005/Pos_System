package com.ujwal.Ujwal.Pos.System.PayLoad;

import com.ujwal.Ujwal.Pos.System.Entity.UserRole;

import java.time.LocalDateTime;

public class UserDto {
    private Long id;
    private String email;
    private String fullName;
    private String phone;
    private LocalDateTime lastLogin;
    private UserRole userRole;

    public UserDto() {}

    public UserDto(Long id, String email, String fullName, String phone, LocalDateTime lastLogin, UserRole userRole) {
        this.id = id;
        this.email = email;
        this.fullName = fullName;
        this.phone = phone;
        this.lastLogin = lastLogin;
        this.userRole = userRole;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public LocalDateTime getLastLogin() { return lastLogin; }
    public void setLastLogin(LocalDateTime lastLogin) { this.lastLogin = lastLogin; }

    public UserRole getUserRole() { return userRole; }
    public void setUserRole(UserRole userRole) { this.userRole = userRole; }
}
