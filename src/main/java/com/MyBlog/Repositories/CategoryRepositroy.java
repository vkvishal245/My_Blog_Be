package com.MyBlog.Repositories;

import com.MyBlog.Entity.Categories;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepositroy  extends JpaRepository<Categories,Integer> {
}
