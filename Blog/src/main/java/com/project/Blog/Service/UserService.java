package com.project.Blog.Service;

import com.project.Blog.Models.User;

import java.util.UUID;

public interface UserService {
    User getUserById(UUID id);
}
