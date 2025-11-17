package com.MyBlog.Services.implement;

import com.MyBlog.Entity.Comment;
import com.MyBlog.Entity.Post;
import com.MyBlog.Exceptions.ResourceNotFoundException;
import com.MyBlog.Repositories.CommentRepo;
import com.MyBlog.Repositories.postRepository;
import com.MyBlog.Services.commentService;
import com.MyBlog.payload.commentDto;
import lombok.Setter;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class commentImpl implements commentService {
    @Autowired
    private CommentRepo comRepo;
    @Autowired
    private ModelMapper modermapper;

    @Autowired
    private postRepository postRepo;
    @Override
    public commentDto addComment(commentDto commentdto, Integer postId) {
        Post temp = this.postRepo.findById(postId).orElseThrow(()-> new ResourceNotFoundException("post", "postId", postId));


        Comment comment = this.modermapper.map(commentdto, Comment.class);
      comment.setPost(temp);
       Comment temp2 =  this.comRepo.save(comment);
       return this.modermapper.map(temp2, commentDto.class);



    }

    @Override
    public boolean deletet(Integer commentId) {
        Comment comt = this.comRepo.findById(commentId).orElseThrow(()-> new ResourceNotFoundException("comment", "commentId", commentId));

      this.comRepo.delete(comt);
      return true;
    }
}
