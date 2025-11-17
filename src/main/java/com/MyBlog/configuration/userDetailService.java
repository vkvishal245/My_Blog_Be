package com.MyBlog.configuration;

import com.MyBlog.Entity.Users;
import com.MyBlog.Exceptions.ResourceNotFoundException;
import com.MyBlog.Repositories.UserRepositroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class userDetailService implements UserDetailsService {
    @Autowired
    private UserRepositroy userRepo;
    @Override	
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // loading user from dataase by username
        Users user = this.userRepo.findByEmail(username).orElseThrow(() -> new ResourceNotFoundException("userName ", "email:" + username, 00));
        System.out.println(user.getUsername());
        return new User(user.getUsername(), user.getPassword(), user.getAuthorities());
    }
}
