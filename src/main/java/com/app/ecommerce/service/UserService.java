package com.app.ecommerce.service;

import com.app.ecommerce.dto.LoginRequest;
import com.app.ecommerce.entity.User;

public interface UserService {

    User registerUser(User user);

    User login(LoginRequest request);

    User getUserById(Long id);

    User updateUser(Long id, User user);

    void deleteUser(Long id);
}
