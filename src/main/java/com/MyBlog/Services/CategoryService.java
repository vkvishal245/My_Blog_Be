package com.MyBlog.Services;

import com.MyBlog.payload.CategoryDto;

import java.util.List;


public interface CategoryService {

    // create
    CategoryDto createCategory(CategoryDto user);

    //update
    CategoryDto updateCategory(CategoryDto user, Integer userid);

    //get one
    CategoryDto getCategory(Integer userid);

    //get all
    List<CategoryDto> getAll();

    // delete
    boolean deleteCategory(Integer userid);


}
