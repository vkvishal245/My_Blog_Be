package com.MyBlog.Services;

import com.MyBlog.Entity.Comment;
import com.MyBlog.payload.commentDto;

public interface commentService {
    public commentDto addComment(commentDto comment, Integer postId);
    public boolean deletet(Integer commentId);
}
