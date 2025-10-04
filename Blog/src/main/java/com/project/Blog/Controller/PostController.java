package com.project.Blog.Controller;

import com.project.Blog.Dto.*;
import com.project.Blog.Mapper.PostMapper;
import com.project.Blog.Models.Post;
import com.project.Blog.Models.User;
import com.project.Blog.Service.PostService;
import com.project.Blog.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    @Autowired
    private PostService postService;
    @Autowired
    private  PostMapper postMapper;
    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<List<PostDto>> getAllPosts(
            @RequestParam(required=false) UUID categoryId,
            @RequestParam(required = false) UUID tagId
    ) {
        List<Post> posts = postService.getAllPosts(categoryId, tagId);
        List<PostDto> postDtos=posts.stream().map(
                postMapper::toDto
        ).toList();

        return ResponseEntity.ok(postDtos);

    }

    @GetMapping("/drafts")
    public ResponseEntity<List<PostDto>> getAllDrafts(@RequestAttribute UUID userId) {
        User loggedInUser=userService.getUserById(userId);
        List<Post> draftPosts=postService.getDraftPosts(loggedInUser);
        List<PostDto> postDtos=draftPosts.stream()
                .map(postMapper::toDto).toList();
        return ResponseEntity.ok(postDtos);

    }

    @PostMapping
    public ResponseEntity<PostDto> createPost(
            @RequestBody CreatePostRequestDto createPostRequestDto,
            @RequestAttribute UUID userId
    ) {
        User loggedInUser=userService.getUserById(userId);

        CreatePostRequest createPostRequest=postMapper.toCreatePostRequest(createPostRequestDto);
        Post createdPost =postService.createpost(loggedInUser, createPostRequest);
        PostDto postDto=postMapper.toDto(createdPost);
        return new ResponseEntity<>(postDto, HttpStatus.CREATED);

    }

    @PutMapping("/{id}")
    public ResponseEntity<PostDto> updatePost(
            @PathVariable UUID id, @RequestBody UpdatePostDto  updatePostDto
            ){
        UpdatePostRequest updatePostRequest=postMapper.toUpdatePostRequest(updatePostDto);

       Post updatedPost= postService.updatePost(id, updatePostRequest);

       PostDto postDto=postMapper.toDto(updatedPost);
       return ResponseEntity.ok(postDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostDto> getPostById(@PathVariable UUID id) {
            Post post=postService.getPostById(id);
            PostDto postDto=postMapper.toDto(post);
            return ResponseEntity.ok(postDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable UUID id) {
        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }

}
