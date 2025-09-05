package com.ujwal.Ujwal.Pos.System.Service;

import com.ujwal.Ujwal.Pos.System.Entity.Category;
import com.ujwal.Ujwal.Pos.System.Entity.Product;
import com.ujwal.Ujwal.Pos.System.Entity.Store;
import com.ujwal.Ujwal.Pos.System.Entity.User;
import com.ujwal.Ujwal.Pos.System.Interface.ProductService;
import com.ujwal.Ujwal.Pos.System.Mapper.ProductMapper;
import com.ujwal.Ujwal.Pos.System.PayLoad.ProductDto;
import com.ujwal.Ujwal.Pos.System.Repository.CategoryRepository;
import com.ujwal.Ujwal.Pos.System.Repository.ProductRepository;
import com.ujwal.Ujwal.Pos.System.Repository.StoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private StoreRepository storeRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public ProductDto createProduct(ProductDto productDTO, User user) {
        Store store = storeRepository.findById(productDTO.getStoreId())
                .orElseThrow(() -> new RuntimeException("Store not found with id: " + productDTO.getStoreId()));
        Category category = categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + productDTO.getCategoryId()));

        Product product = ProductMapper.toEntity(productDTO, store, category);
        product = productRepository.save(product);

        return ProductMapper.toDto(product);
    }

    @Override
    public ProductDto updateProduct(Long id, ProductDto productDTO, User user) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        Store store = storeRepository.findById(productDTO.getStoreId())
                .orElseThrow(() -> new RuntimeException("Store not found with id: " + productDTO.getStoreId()));

        Category category = categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + productDTO.getCategoryId()));

        ProductMapper.updateEntity(productDTO, product, store, category);
        product = productRepository.save(product);

        return ProductMapper.toDto(product);
    }

    @Override
    public void deleteProduct(Long id, User user) {
        productRepository.findById(id).ifPresentOrElse(
                productRepository::delete,
                () -> { throw new RuntimeException("Product not found with id: " + id); }
        );
    }

    @Override
    public List<ProductDto> getProductsByStoreId(Long storeId) {
        List<Product> products = productRepository.findByStoreId(storeId);
        return products.stream()
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> searchByKeyword(Long storeId, String keyword) {
        List<Product> products = productRepository.searchByKeyword(storeId, keyword);
        return products.stream()
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
    }
}
