package com.ujwal.Ujwal.Pos.System.Controller;

import com.ujwal.Ujwal.Pos.System.Entity.Status;
import com.ujwal.Ujwal.Pos.System.Entity.User;
import com.ujwal.Ujwal.Pos.System.Entity.UserRole;
import com.ujwal.Ujwal.Pos.System.Interface.ProductService;
import com.ujwal.Ujwal.Pos.System.Interface.UserService;
import com.ujwal.Ujwal.Pos.System.PayLoad.ApiResponse;
import com.ujwal.Ujwal.Pos.System.PayLoad.ProductDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<ApiResponse> createProduct(@RequestBody ProductDto productDto,
                                                     @RequestHeader("Authorization") String jwt) {
        try {
            User user = userService.getCurrentUser(jwt);
            if (user.getUserRole() == UserRole.ROLE_STORE_MANGER) {
                ProductDto createdProduct = productService.createProduct(productDto, user);
                ApiResponse response = new ApiResponse("Product created successfully", createdProduct, Status.SUCCESS);
                return ResponseEntity.status(HttpStatus.CREATED).body(response);
            } else {
                ApiResponse errorResponse = new ApiResponse("Unauthorized: Only Store Managers can create products", null, Status.ERROR);
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponse);
            }
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to create product: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateProduct(@PathVariable Long id,
                                                     @RequestBody ProductDto productDto,
                                                     @RequestHeader("Authorization") String jwt) {
        try {
            User user = userService.getCurrentUser(jwt);
            if (user.getUserRole() == UserRole.ROLE_STORE_MANGER) {
                ProductDto updatedProduct = productService.updateProduct(id, productDto, user);
                ApiResponse response = new ApiResponse("Product updated successfully", updatedProduct, Status.SUCCESS);
                return ResponseEntity.ok(response);
            } else {
                ApiResponse errorResponse = new ApiResponse("Unauthorized: Only Store Managers can update products", null, Status.ERROR);
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponse);
            }
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to update product: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteProduct(@PathVariable Long id,
                                                     @RequestHeader("Authorization") String jwt) {
        try {
            User user = userService.getCurrentUser(jwt);
            if (user.getUserRole() == UserRole.ROLE_STORE_MANGER) {
                productService.deleteProduct(id, user);
                ApiResponse response = new ApiResponse("Product deleted successfully", null, Status.SUCCESS);
                return ResponseEntity.ok(response);
            } else {
                ApiResponse errorResponse = new ApiResponse("Unauthorized: Only Store Managers can delete products", null, Status.ERROR);
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponse);
            }
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to delete product: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @GetMapping("/store/{storeId}")
    public ResponseEntity<ApiResponse> getProductsByStore(@PathVariable Long storeId) {
        try {
            List<ProductDto> products = productService.getProductsByStoreId(storeId);
            ApiResponse response = new ApiResponse("Products fetched successfully", products, Status.SUCCESS);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to fetch products: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @GetMapping("/store/{storeId}/search")
    public ResponseEntity<ApiResponse> searchProductsByKeyword(@PathVariable Long storeId,
                                                               @RequestParam String keyword) {
        try {
            List<ProductDto> products = productService.searchByKeyword(storeId, keyword);
            ApiResponse response = new ApiResponse("Products search results", products, Status.SUCCESS);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse("Failed to search products: " + e.getMessage(), null, Status.ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}
