package com.ujwal.Ujwal.Pos.System.PayLoad;

import com.ujwal.Ujwal.Pos.System.Entity.StoreContact;
import com.ujwal.Ujwal.Pos.System.Entity.StoreStatus;
import com.ujwal.Ujwal.Pos.System.Entity.User;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class StoreDto {

    private Long id;

    @NotBlank(message = "Brand must not be blank")
    @Size(max = 100, message = "Brand must not exceed 100 characters")
    private String brand;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @NotBlank(message = "Store type must not be blank")
    @Size(max = 50, message = "Store type must not exceed 50 characters")
    private String storeType;

    @NotNull(message = "Store status must not be null")
    private StoreStatus storeStatus;
    private StoreContact storeContact;
    private User user;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public StoreContact getStoreContact() {
        return storeContact;
    }

    public void setStoreContact(StoreContact storeContact) {
        this.storeContact = storeContact;
    }

    public StoreDto() {
    }

    public StoreDto(Long id, String brand, String description, LocalDateTime createdAt,
                    LocalDateTime updatedAt, String storeType, StoreStatus storeStatus) {
        this.id = id;
        this.brand = brand;
        this.description = description;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.storeType = storeType;
        this.storeStatus = storeStatus;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getStoreType() {
        return storeType;
    }

    public void setStoreType(String storeType) {
        this.storeType = storeType;
    }

    public StoreStatus getStoreStatus() {
        return storeStatus;
    }

    public void setStoreStatus(StoreStatus storeStatus) {
        this.storeStatus = storeStatus;
    }
}
