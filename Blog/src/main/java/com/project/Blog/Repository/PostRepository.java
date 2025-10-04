package com.project.Blog.Repository;

import com.project.Blog.Models.Category;
import com.project.Blog.Models.Post;
import com.project.Blog.Models.Tag;
import com.project.Blog.Models.User;
import com.project.Blog.PostStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PostRepository extends JpaRepository<Post, UUID> {
        List<Post> findAllByStatusAndCategoryAndTagsContaining(PostStatus status
                , Category category, Tag tag);
        // Exact match on Category entity
        List<Post> findAllByStatusAndCategory(PostStatus status, Category category);

        // Contains specific Tag in tags collection
        List<Post> findAllByStatusAndTags(PostStatus status, Tag tag);

        //   List<Post> findAllByStatusAndCategoryContaining(PostStatus status, Category category);
     //  List<Post> findAllByStatusAndTagsContaining(PostStatus status, Tag tag);
        List<Post> findAllByStatus(PostStatus status);

        List<Post> findAllByAuthorAndStatus(User author, PostStatus status);
}
