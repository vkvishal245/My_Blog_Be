package com.MyBlog.JwtAuthantication;

import lombok.Data;

@Data
public class JwtAuthRequest {
    private String username;
    private  String password;
}
