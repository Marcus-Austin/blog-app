package com.austin.blog.service;

import java.util.UUID;

import com.austin.blog.domain.entity.User;

public interface UserService {

    User getUserById(UUID id);

}
