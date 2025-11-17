package com.MyBlog.Controller;


import com.MyBlog.Services.CategoryService;
import com.MyBlog.payload.CategoryDto;

//import com.MyBlog.payload.usersDto;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @Autowired
    private CategoryService catservice;

    @PostMapping("/")
    public ResponseEntity<CategoryDto> addCat(@Valid @RequestBody  CategoryDto cat1){
        CategoryDto createdCat = this.catservice.createCategory(cat1);
        return new ResponseEntity<>(createdCat, HttpStatus.CREATED);
    }

    @PutMapping("/{catId}")
    public ResponseEntity<CategoryDto> updateCate(@RequestBody CategoryDto cat ,@PathVariable Integer catId){
        CategoryDto updated = catservice.updateCategory(cat,catId);
        return new ResponseEntity<>(updated, HttpStatus.OK);

    }

    @DeleteMapping("/{catId}")
    public boolean delete(@PathVariable Integer catId)
    {
        return this.catservice.deleteCategory(catId);
    }

    @GetMapping("/{catId}")
    public CategoryDto getCatById(@PathVariable Integer catId){
        CategoryDto cat1 = this.catservice.getCategory(catId);
        return cat1;
    }
    @GetMapping("/all")
    public List<CategoryDto> getallcategory(){
        List<CategoryDto> temp = catservice.getAll();
        return temp;
    }




}
