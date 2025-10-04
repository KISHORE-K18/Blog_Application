package com.project.Blog.Service.impl;

import com.project.Blog.Dto.CreatePostRequest;
import com.project.Blog.Dto.UpdatePostRequest;
import com.project.Blog.Models.Category;
import com.project.Blog.Models.Post;
import com.project.Blog.Models.Tag;
import com.project.Blog.Models.User;
import com.project.Blog.PostStatus;
import com.project.Blog.Repository.PostRepository;
import com.project.Blog.Service.CategoryService;
import com.project.Blog.Service.PostService;
import com.project.Blog.Service.TagService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private  PostRepository postRepository;

    @Autowired
    private  CategoryService categoryService;

    @Autowired
    private  TagService tagService;

    private static final int WORDS_PER_MINUTE = 200;

    @Override
    public Post getPostById(UUID id) {
       return  postRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Post does not exist with id: " + id));
    }

    @Override
    public List<Post> getAllPosts(UUID categoryId, UUID tagId) {
        if (categoryId != null && tagId != null) {
            Category category = categoryService.getCategoryById(categoryId);
            Tag tag = tagService.getTagById(tagId);

            return postRepository.findAllByStatusAndCategoryAndTagsContaining(
                    PostStatus.PUBLISHED,
                    category,
                    tag
            );

        }
        if(categoryId!=null) {
            Category category = categoryService.getCategoryById(categoryId);

            return postRepository.findAllByStatusAndCategory(
                    PostStatus.PUBLISHED,
                    category
            );
        }

        if(tagId!=null) {
            Tag tag = tagService.getTagById(tagId);
            return postRepository.findAllByStatusAndTags(
                    PostStatus.PUBLISHED,
                    tag
            );
        }

        return postRepository.findAllByStatus(PostStatus.PUBLISHED);

    }

    @Override
    public List<Post> getDraftPosts(User user) {
         return postRepository.findAllByAuthorAndStatus(user, PostStatus.DRAFT);

    }

    @Override
    public Post createpost(User user, CreatePostRequest createPostRequest) {
        Post newPost = new Post();
        newPost.setTitle(createPostRequest.getTitle());
        newPost.setContent(createPostRequest.getContent());
        newPost.setStatus(createPostRequest.getStatus());
        newPost.setAuthor(user);
        newPost.setReadingTime(calculateReadindTime(createPostRequest.getContent()));

      Category category=  categoryService.getCategoryById(createPostRequest.getCategoryId());
      newPost.setCategory(category);

      Set<UUID> tagIds=createPostRequest.getTagIds();
     List<Tag> tags= tagService.getTagByIds(tagIds);
     newPost.setTags(new HashSet<>(tags));
     return postRepository.save(newPost);
    }

    @Override
    public Post updatePost(UUID id, UpdatePostRequest updatePostRequest) {
        Post existingPost=postRepository.findById(id).
                orElseThrow(()-> new EntityNotFoundException("Post not exist with id: " + id));

        existingPost.setTitle(updatePostRequest.getTitle());
        String postContent=updatePostRequest.getContent();
        existingPost.setContent(postContent);
        existingPost.setStatus(updatePostRequest.getStatus());
        existingPost.setReadingTime(calculateReadindTime(postContent));

        UUID updatePostRequestCategoryId=updatePostRequest.getCategoryId();

        if(!existingPost.getCategory().getId().equals(updatePostRequestCategoryId)) {
            Category newCategory = categoryService.getCategoryById(updatePostRequest.getCategoryId());
            existingPost.setCategory(newCategory);
        }

        Set<UUID> existingTagIds=existingPost.getTags()
                .stream().map(Tag::getId).collect(Collectors.toSet());

        Set<UUID> updatePostRequestTagsIds=updatePostRequest.getTagIds();

        if(!existingTagIds.containsAll(updatePostRequestTagsIds)) {
            List<Tag> newTags = tagService.getTagByIds(updatePostRequestTagsIds);
            existingPost.setTags(new HashSet<>(newTags));
        }
        return postRepository.save(existingPost);

    }

    @Override
    public void deletePost(UUID id) {
        Post post = getPostById(id);
        postRepository.delete(post);
    }

    private Integer calculateReadindTime(String content) {
        if(content==null||content.isEmpty())
            return 0;

        int wordCount=content.trim().split("\\s+").length;
        return (int) Math.ceil((double)wordCount/WORDS_PER_MINUTE);

    }
}
