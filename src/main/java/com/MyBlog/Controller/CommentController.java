package com.MyBlog.Controller;


import com.MyBlog.Services.commentService;
import com.MyBlog.payload.commentDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/post")
public class CommentController {
    @Autowired
    private commentService commentSer;

    //add comment
    @PostMapping("/{postId}/comment")
    ResponseEntity<commentDto> addcomment(@RequestBody commentDto comment, @PathVariable Integer postId)
    {
        commentDto temp = this.commentSer.addComment(comment, postId);
        return new ResponseEntity<>(temp, HttpStatus.CREATED);
    }

    @DeleteMapping("/{comId}")
    public boolean deleteComment(@PathVariable Integer comId)
    {
       return this.commentSer.deletet(comId);

    }
}
