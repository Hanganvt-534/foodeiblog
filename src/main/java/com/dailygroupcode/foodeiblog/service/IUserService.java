package com.dailygroupcode.foodeiblog.service;

import com.dailygroupcode.foodeiblog.dto.request.AuthRequest;
import com.dailygroupcode.foodeiblog.dto.request.UserRequest;
import com.dailygroupcode.foodeiblog.dto.response.ApiResponse;
import com.dailygroupcode.foodeiblog.dto.response.AuthResponse;
import com.dailygroupcode.foodeiblog.dto.response.UsersResponse;
import com.dailygroupcode.foodeiblog.model.Users;
import org.apache.catalina.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IUserService {
    Users findByName(String name);
    
  Page<UsersResponse> findAll(Pageable pageable);

    ApiResponse<Page<Users>> getAllUsers(Pageable pageable);
     UsersResponse create(UserRequest userRequest);

    ApiResponse<UsersResponse> findById(Long id);
}
