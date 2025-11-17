package com.MyBlog.Repositories;

import com.MyBlog.Entity.Categories;
import com.MyBlog.Entity.Post;
import com.MyBlog.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface postRepository extends JpaRepository<Post,Integer> {


    // both are overloaded by us
    List<Post> findByUser(Users user);
    List<Post> findByCategory(Categories category);
}
