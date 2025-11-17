package com.MyBlog.payload;

import com.MyBlog.Entity.Comment;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
public class postDto {
    //id is auto generated
    private String title;
    private String content;

    private String imageName;

    private usersDto user;

    private CategoryDto category;

    private Set<Comment> comments = new HashSet<>();
}
