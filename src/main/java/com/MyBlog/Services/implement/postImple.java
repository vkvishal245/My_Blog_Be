package com.MyBlog.Services.implement;

import com.MyBlog.Entity.Categories;
import com.MyBlog.Entity.Post;
import com.MyBlog.Entity.Users;
import com.MyBlog.Exceptions.ResourceNotFoundException;
import com.MyBlog.Repositories.CategoryRepositroy;
import com.MyBlog.Repositories.UserRepositroy;
import com.MyBlog.Repositories.postRepository;
import com.MyBlog.Services.postServices;
import com.MyBlog.payload.postDto;
import org.apache.catalina.User;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.Banner;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class postImple implements postServices {

    @Autowired
    private postRepository postrepo;

    @Autowired
    private ModelMapper modelmapper;

    @Autowired
    private UserRepositroy userRepo;

    @Autowired
    private CategoryRepositroy catRepo;

    @Autowired
    private ModelMapper modelMapper ;


    //1####### create
    @Override
    public postDto addPost(postDto postdto, Integer userId, Integer catId) {
        Users user1 = userRepo.findById(userId).orElseThrow(()->new ResourceNotFoundException("user", "user Id", userId));
        Categories cat1 = catRepo.findById(catId).orElseThrow(()->new ResourceNotFoundException("category ", "cat id" , catId));
        Post post = modelmapper.map(postdto, Post.class);
        post.setIamgeName("default.png");
        post.setPostdate(new Date());
        post.setUser(user1);
        post.setCategory(cat1);
        Post savePost = postrepo.save(post);

        return this.modelmapper.map(savePost, postDto.class);
    }

    //2####### update

    @Override
    public postDto updatePost(postDto postdto, Integer postId) {
        Post temp = postrepo.findById(postId).orElseThrow(()-> new ResourceNotFoundException("post ", "post id ", postId));
        postDto updatepost = this.modelMapper.map(temp, postDto.class);
        updatepost.setCategory(postdto.getCategory());
        updatepost.setUser(postdto.getUser());
        updatepost.setTitle(postdto.getTitle());
        updatepost.setContent(postdto.getContent());

        Post updatedpost = this.modelMapper.map(updatepost, Post.class);
          Post tempu = postrepo.save(updatedpost);


        return this.modelmapper.map(tempu, postDto.class);
    }

    //3####### Delete
    @Override
    public boolean deletePost(Integer postId) {
        Post delpost = postrepo.findById(postId).orElseThrow(()-> new ResourceNotFoundException("post", "postId", postId));
       this.postrepo.delete(delpost);
       return true;
    }


    //4####### find by id
    @Override
    public postDto getPost(Integer postId) {

        Post post = this.postrepo.findById(postId).orElseThrow(()-> new ResourceNotFoundException("posts ", "post Id" , postId));
        postDto postdto = this.modelMapper.map(post, postDto.class);
        return postdto;
    }


    //5####### find by category
    @Override
    public List<postDto> getPostByCategory(Integer catId) {
        Categories cat = this.catRepo.findById(catId).orElseThrow(()-> new ResourceNotFoundException("category ", "categoryid " , catId));
        List<Post> postlist = this.postrepo.findByCategory(cat);

        List<postDto> postDtoslist = postlist.stream().map((post)-> this.modelMapper.map(post, postDto.class))
                .collect(Collectors.toList());
        return postDtoslist;
    }


    //6####### find by user
    @Override
    public List<postDto> getPostByUser(Integer userId) {
        Users user = this.userRepo.findById(userId).orElseThrow(()->
                new ResourceNotFoundException("user", "user Id", userId));
        List<Post> postlist = this.postrepo.findByUser(user);
        List<postDto> postDtoList = postlist.stream().map((post)->this.modelMapper.map(post, postDto.class)).collect(Collectors.toList());

        return postDtoList;
    }

//7 ########### search
    @Override
    public List<postDto> searchPost(String keywords) {
        return null;
    }

    //8####### all post
    public List<postDto> getAllPost(){
        List<Post> list = this.postrepo.findAll();
        List<postDto> allpost = list.stream().map((posts)-> this.modelMapper.map(posts, postDto.class))
                .collect(Collectors.toList());
        return allpost;

    }
}
