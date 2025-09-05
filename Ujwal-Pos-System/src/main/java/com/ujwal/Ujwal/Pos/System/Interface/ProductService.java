package com.ujwal.Ujwal.Pos.System.Interface;

import com.ujwal.Ujwal.Pos.System.Entity.User;
import com.ujwal.Ujwal.Pos.System.PayLoad.ProductDto;

import java.util.List;

public interface ProductService {

    ProductDto createProduct(ProductDto productDTO, User user);

    ProductDto updateProduct(Long id, ProductDto productDTO, User user);

    void deleteProduct(Long id, User user);

    List<ProductDto> getProductsByStoreId(Long storeId);

    List<ProductDto> searchByKeyword(Long storeId, String keyword);
}
