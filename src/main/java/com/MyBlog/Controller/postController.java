package com.MyBlog.Controller;

import com.MyBlog.Services.CategoryService;
import com.MyBlog.Services.postServices;
import com.MyBlog.payload.postDto;
import org.hibernate.event.spi.PostDeleteEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.xml.transform.OutputKeys;
import java.util.List;

@RestController
@RequestMapping("/api/post")
public class postController {

    @Autowired
    protected postServices postservice;



    //3 created new post

    @PostMapping("/user/{userid}/cat/{catid}")
    public ResponseEntity<postDto> createPost(@RequestBody postDto postdto,
                                              @PathVariable Integer userid,
                                              @PathVariable Integer catid){
       postDto temp =  postservice.addPost(postdto, userid, catid);
       return new ResponseEntity<postDto>(temp, HttpStatus.CREATED);

    }


    //4 getall
    @GetMapping("/all")
    public ResponseEntity<List<postDto>> getall(){
        List<postDto> temp = this.postservice.getAllPost();
        return new ResponseEntity<List<postDto>>(temp, HttpStatus.OK);
    }

    // 2 #########
    @GetMapping("/{postId}")
    public ResponseEntity<postDto> getonepost(@PathVariable Integer postId){
        postDto temp = this.postservice.getPost(postId);
        return new ResponseEntity<>(temp, HttpStatus.OK);
    }

    //5 update post
    @PutMapping("/{postId}")
    public ResponseEntity<postDto> update(@RequestBody postDto postdto ,@PathVariable Integer postId){
        postDto updatedpost = this.postservice.updatePost(postdto, postId);
        return new  ResponseEntity<>(updatedpost,HttpStatus.OK);

    }

    // 6 delete post
    @DeleteMapping("/{postId}")
    public ResponseEntity<Boolean> delete(@PathVariable Integer postId){
         boolean temp = this.postservice.deletePost(postId);
         return new ResponseEntity<>(temp, HttpStatus.OK);
    }
    //7 find by category
    @GetMapping("/category/{catId}/posts")
    public ResponseEntity<List<postDto>> allPostByCategory(@PathVariable Integer catId){
        List<postDto> postlistCat = this.postservice.getPostByCategory(catId);
     return new ResponseEntity<List<postDto>>(postlistCat,HttpStatus.OK);
    }

    // 8find by user
    @GetMapping("/user/{userId}/posts")
    public ResponseEntity<List<postDto>> byuserId(@PathVariable Integer userId)
    {
        List<postDto> postlistbyuser = this.postservice.getPostByUser(userId);
       return new ResponseEntity<List<postDto>>(postlistbyuser, HttpStatus.OK);
    }



}
