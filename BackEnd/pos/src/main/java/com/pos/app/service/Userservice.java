package com.pos.app.service;

import java.util.List;

import com.pos.app.dto.UserRequest;
import com.pos.app.dto.UserResponse;

public interface Userservice {
    
    UserResponse createUser(UserRequest request);

    String getUserRole(String email);

    List<UserResponse>fetchUsersData();

    void  deleteUser(String id);
}
