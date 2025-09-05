package com.ujwal.Ujwal.Pos.System.Mapper;

import com.ujwal.Ujwal.Pos.System.Entity.Category;
import com.ujwal.Ujwal.Pos.System.Entity.Product;
import com.ujwal.Ujwal.Pos.System.Entity.Store;
import com.ujwal.Ujwal.Pos.System.PayLoad.ProductDto;

public class ProductMapper {

    public static ProductDto toDto(Product product) {
        if (product == null) {
            return null;
        }
        ProductDto dto = new ProductDto();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setSku(product.getSku());
        dto.setMrp(product.getMrp());
        dto.setSellingPrice(product.getSellingPrice());
        dto.setBrand(product.getBrand());
        dto.setImage(product.getImage());
        if (product.getStore() != null) {
            dto.setStoreId(product.getStore().getId());
        }
        if (product.getCategory() != null) {
            dto.setCategoryId(product.getCategory().getId());
        }
        dto.setCreatedAt(product.getCreatedAt());
        dto.setUpdatedAt(product.getUpdatedAt());

        return dto;
    }

    public static Product toEntity(ProductDto dto, Store store, Category category) {
        if (dto == null) {
            return null;
        }
        Product product = new Product();
        product.setId(dto.getId());
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setSku(dto.getSku());
        product.setMrp(dto.getMrp());
        product.setSellingPrice(dto.getSellingPrice());
        product.setBrand(dto.getBrand());
        product.setImage(dto.getImage());
        product.setStore(store);
        product.setCategory(category);

        // Note: createdAt and updatedAt are usually handled by entity lifecycle listeners

        return product;
    }

    public static void updateEntity(ProductDto dto, Product product, Store store, Category category) {
        if (dto == null || product == null) {
            return;
        }
        // Usually ID and timestamps are not updated here
        if (dto.getName() != null) {
            product.setName(dto.getName());
        }
        if (dto.getDescription() != null) {
            product.setDescription(dto.getDescription());
        }
        if (dto.getSku() != null) {
            product.setSku(dto.getSku());
        }
        if (dto.getMrp() != null) {
            product.setMrp(dto.getMrp());
        }
        if (dto.getSellingPrice() != null) {
            product.setSellingPrice(dto.getSellingPrice());
        }
        if (dto.getBrand() != null) {
            product.setBrand(dto.getBrand());
        }
        if (dto.getImage() != null) {
            product.setImage(dto.getImage());
        }
        if (store != null) {
            product.setStore(store);
        }
        if (category != null) {
            product.setCategory(category);
        }
    }
}
