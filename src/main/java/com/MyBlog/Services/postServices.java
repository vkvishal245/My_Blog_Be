package com.MyBlog.Services;

import com.MyBlog.payload.postDto;

import java.util.List;

public interface postServices {

    postDto addPost(postDto postdto, Integer userId, Integer catId);
    postDto updatePost(postDto postdto , Integer postId);
    boolean deletePost(Integer postId);
    postDto getPost(Integer postId);


    List<postDto> getPostByCategory(Integer catId);

    List<postDto> getPostByUser(Integer userId);

    List<postDto> searchPost(String keywords);

    List<postDto> getAllPost();


}
