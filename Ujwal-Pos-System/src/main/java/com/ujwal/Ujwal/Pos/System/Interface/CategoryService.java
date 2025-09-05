package com.ujwal.Ujwal.Pos.System.Interface;

import com.ujwal.Ujwal.Pos.System.PayLoad.CategoryDto;

import java.util.List;

public interface CategoryService {

    CategoryDto createCategory(CategoryDto dto);

    List<CategoryDto> getCategoriesByStore(Long storeId);

    CategoryDto updateCategory(Long id, CategoryDto dto);

    void deleteCategory(Long id);
}
