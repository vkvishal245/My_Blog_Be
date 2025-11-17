package com.MyBlog.Repositories;

import com.MyBlog.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepositroy extends JpaRepository<Users,Integer> {
    Optional<Users> findByEmail(String email);
}
