package com.ujwal.Ujwal.Pos.System.Controller;

import com.ujwal.Ujwal.Pos.System.Entity.Status;
import com.ujwal.Ujwal.Pos.System.Entity.User;
import com.ujwal.Ujwal.Pos.System.Exception.UnauthorizedException;
import com.ujwal.Ujwal.Pos.System.Interface.StoreService;
import com.ujwal.Ujwal.Pos.System.Interface.UserService;
import com.ujwal.Ujwal.Pos.System.PayLoad.ApiResponse;
import com.ujwal.Ujwal.Pos.System.PayLoad.StoreDto;
import com.ujwal.Ujwal.Pos.System.confrig.JwtProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/store")
public class StoreController {

    @Autowired
    private StoreService storeService;

    @Autowired
    private UserService userService;
    @Autowired
    private JwtProvider jwtProvider;
    @PostMapping
    public ResponseEntity<ApiResponse> createStore(@RequestBody StoreDto storeDto,
                                                   @RequestHeader("Authorization") String jwt) {
        try {
            User user = userService.getCurrentUser(jwt);
            StoreDto createdStore = storeService.createStore(storeDto, user);
            ApiResponse response = new ApiResponse("Store created successfully", createdStore, Status.SUCCESS);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to create store: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getStoreById(@PathVariable Long id,
                                                    @RequestHeader("Authorization") String jwt) {
        try {
            StoreDto store = storeService.getStoreById(id);
            ApiResponse response = new ApiResponse("Store fetched successfully", store, Status.SUCCESS);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to fetch store: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }
    }

    @GetMapping
    public ResponseEntity<ApiResponse> getAllStores(@RequestHeader("Authorization") String jwt) {
        try {
            List<StoreDto> stores = storeService.getAllStores();
            ApiResponse response = new ApiResponse("Stores fetched successfully", stores, Status.SUCCESS);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to fetch stores: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateStore(@PathVariable Long id,
                                                   @RequestBody StoreDto storeDto,
                                                   @RequestHeader("Authorization") String jwt) {
        try {

            String token = jwt.replace("Bearer ", "");
            Long userId = jwtProvider.getUserIdFromToken(token);
            String userRole = jwtProvider.getUserRoleFromToken(token);

            StoreDto updatedStore = storeService.updateStore(id, storeDto, userId, userRole);
            ApiResponse response = new ApiResponse("Store updated successfully", updatedStore, Status.SUCCESS);
            return ResponseEntity.ok(response);
        } catch (UnauthorizedException e) {
            ApiResponse errorResponse = new ApiResponse("Unauthorized: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponse);
        } catch (RuntimeException e) {
            ApiResponse errorResponse = new ApiResponse("Failed to update store: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to update store: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteStore(@PathVariable Long id,
                                                   @RequestHeader("Authorization") String jwt) {
        try {
            StoreDto deletedStore = storeService.deleteStore(id);
            ApiResponse response = new ApiResponse("Store deleted successfully", deletedStore, Status.SUCCESS);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to delete store: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<ApiResponse> getStoreByEmployee(@PathVariable Long employeeId,
                                                          @RequestHeader("Authorization") String jwt) {
        try {
            StoreDto store = storeService.getStoreByEmployee(employeeId);
            ApiResponse response = new ApiResponse("Store fetched successfully", store, Status.SUCCESS);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to fetch store for employee: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }
    }

    @GetMapping("/admin")
    public ResponseEntity<ApiResponse> getStoreByAdmin(@RequestHeader("Authorization") String jwt) {
        try {
            User user = userService.getCurrentUser(jwt);
            StoreDto store = storeService.getStoreByAdmin(user);
            ApiResponse response = new ApiResponse("Store fetched for admin successfully", store, Status.SUCCESS);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to fetch store for admin: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }
    }
}
