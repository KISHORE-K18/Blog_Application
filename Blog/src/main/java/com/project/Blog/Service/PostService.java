package com.project.Blog.Service;

import com.project.Blog.Dto.CreatePostRequest;
import com.project.Blog.Dto.UpdatePostRequest;
import com.project.Blog.Models.Post;
import com.project.Blog.Models.User;

import java.util.List;
import java.util.UUID;

public interface PostService {
    Post getPostById(UUID id);
    List<Post> getAllPosts(UUID categoryId, UUID tagId);
    List<Post> getDraftPosts(User user);
    Post createpost(User user, CreatePostRequest createPostRequest);
    Post updatePost(UUID id, UpdatePostRequest updatePostRequest);
    void deletePost(UUID id);
}
