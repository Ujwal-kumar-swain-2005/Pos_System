package com.ujwal.Ujwal.Pos.System.Controller;

import com.ujwal.Ujwal.Pos.System.Entity.Status;
import com.ujwal.Ujwal.Pos.System.Entity.User;
import com.ujwal.Ujwal.Pos.System.Entity.UserRole;
import com.ujwal.Ujwal.Pos.System.Interface.BranchService;
import com.ujwal.Ujwal.Pos.System.Interface.UserService;
import com.ujwal.Ujwal.Pos.System.PayLoad.ApiResponse;
import com.ujwal.Ujwal.Pos.System.PayLoad.BranchDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/branches")
public class BranchController {

    @Autowired
    private BranchService branchService;

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<ApiResponse> createBranch(@RequestBody BranchDto branchDto,
                                                    @RequestHeader("Authorization") String jwt) {
        try {
            User user = userService.getCurrentUser(jwt);
            if (user.getUserRole() != UserRole.ROLE_STORE_MANGER) {
                ApiResponse errorResponse = new ApiResponse("Unauthorized: Only Store Managers can create branches", null, Status.ERROR);
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponse);
            }
            BranchDto createdBranch = branchService.createBranch(branchDto, user);
            ApiResponse response = new ApiResponse("Branch created successfully", createdBranch, Status.SUCCESS);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to create branch: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @GetMapping("/store/{storeId}")
    public ResponseEntity<ApiResponse> getBranchesByStore(@PathVariable Long storeId) {
        try {
            List<BranchDto> branches = branchService.getAllBranchesByStoreId(storeId);
            ApiResponse response = new ApiResponse("Branches fetched successfully", branches, Status.SUCCESS);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to fetch branches: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getBranchById(@PathVariable Long id) {
        try {
            BranchDto branch = branchService.getBranchById(id);
            ApiResponse response = new ApiResponse("Branch fetched successfully", branch, Status.SUCCESS);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to fetch branch: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateBranch(@PathVariable Long id,
                                                    @RequestBody BranchDto branchDto,
                                                    @RequestHeader("Authorization") String jwt) {
        try {
            User user = userService.getCurrentUser(jwt);
            if (user.getUserRole() != UserRole.ROLE_STORE_MANGER) {
                ApiResponse errorResponse = new ApiResponse("Unauthorized: Only Store Managers can update branches", null, Status.ERROR);
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponse);
            }
            BranchDto updatedBranch = branchService.updateBranch(id, branchDto, user);
            ApiResponse response = new ApiResponse("Branch updated successfully", updatedBranch, Status.SUCCESS);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to update branch: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteBranch(@PathVariable Long id,
                                                    @RequestHeader("Authorization") String jwt) {
        try {
            User user = userService.getCurrentUser(jwt);
            if (user.getUserRole() != UserRole.ROLE_STORE_MANGER) {
                ApiResponse errorResponse = new ApiResponse("Unauthorized: Only Store Managers can delete branches", null, Status.ERROR);
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponse);
            }
            branchService.deleteBranch(id);
            ApiResponse response = new ApiResponse("Branch deleted successfully", null, Status.SUCCESS);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to delete branch: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}

