package com.ujwal.Ujwal.Pos.System.Controller;

import com.ujwal.Ujwal.Pos.System.Entity.Status;
import com.ujwal.Ujwal.Pos.System.Entity.User;
import com.ujwal.Ujwal.Pos.System.Entity.UserRole;
import com.ujwal.Ujwal.Pos.System.Interface.CategoryService;
import com.ujwal.Ujwal.Pos.System.Interface.UserService;
import com.ujwal.Ujwal.Pos.System.PayLoad.ApiResponse;
import com.ujwal.Ujwal.Pos.System.PayLoad.CategoryDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<ApiResponse> createCategory(@RequestBody CategoryDto categoryDto,
                                                      @RequestHeader("Authorization") String jwt) {
        try {
            User user = userService.getCurrentUser(jwt);
            if (user.getUserRole() != UserRole.ROLE_STORE_MANGER) {
                ApiResponse errorResponse = new ApiResponse("Unauthorized: Only Store Managers can update categories", null, Status.ERROR);
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponse);
            }
            CategoryDto createdCategory = categoryService.createCategory(categoryDto);
            ApiResponse response = new ApiResponse("Category created successfully", createdCategory, Status.SUCCESS);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to create category: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @GetMapping("/store/{storeId}")
    public ResponseEntity<ApiResponse> getCategoriesByStore(@PathVariable Long storeId) {
        try {
            List<CategoryDto> categories = categoryService.getCategoriesByStore(storeId);
            ApiResponse response = new ApiResponse("Categories fetched successfully", categories, Status.SUCCESS);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to fetch categories: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateCategory(@PathVariable Long id,
                                                      @RequestBody CategoryDto categoryDto,
                                                      @RequestHeader("Authorization") String jwt) {
        try {
            User user = userService.getCurrentUser(jwt);
            if (user.getUserRole() != UserRole.ROLE_STORE_MANGER) {
                ApiResponse errorResponse = new ApiResponse("Unauthorized: Only Store Managers can update categories", null, Status.ERROR);
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponse);
            }
            CategoryDto updatedCategory = categoryService.updateCategory(id, categoryDto);
            ApiResponse response = new ApiResponse("Category updated successfully", updatedCategory, Status.SUCCESS);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to update category: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteCategory(@PathVariable Long id,
                                                      @RequestHeader("Authorization") String jwt) {
        try {
            User user = userService.getCurrentUser(jwt);
            if (user.getUserRole() != UserRole.ROLE_STORE_MANGER) {
                ApiResponse errorResponse = new ApiResponse("Unauthorized: Only Store Managers can delete categories", null, Status.ERROR);
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponse);
            }
            categoryService.deleteCategory(id);
            ApiResponse response = new ApiResponse("Category deleted successfully", null, Status.SUCCESS);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to delete category: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}
