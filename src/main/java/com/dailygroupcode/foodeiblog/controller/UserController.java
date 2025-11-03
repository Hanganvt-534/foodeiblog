package com.dailygroupcode.foodeiblog.controller;

import com.dailygroupcode.foodeiblog.dto.request.UserRequest;
import com.dailygroupcode.foodeiblog.dto.response.ApiResponse;
import com.dailygroupcode.foodeiblog.dto.response.UsersResponse;
import com.dailygroupcode.foodeiblog.model.Users;
import com.dailygroupcode.foodeiblog.repository.UserRepository;
import com.dailygroupcode.foodeiblog.service.imp.UserService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ValidationUtils;
import org.springframework.web.bind.annotation.*;

import static org.springframework.validation.ValidationUtils.*;

@Slf4j
@RequestMapping("/user")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@RestController

public class UserController {
    @Autowired
    UserService userService;


    // 🔹 Lấy danh sách tất cả user (có phân trang)
    @GetMapping
    public ApiResponse<?> getAll(@RequestParam(defaultValue = "1") int page,
                                 @RequestParam(defaultValue = "100") int size) {
        Pageable pageable = PageRequest.of(page - 1, size);
        Page<UsersResponse> PageRequest = userService.findAll(pageable);
        return ApiResponse.builder()
                .code(200)
                .message("da lay danh sach tat ca user")
                .build();
    }

    @GetMapping("{id}")
    public ApiResponse<?> getById(@PathVariable Long id, BindingResult bindingResult) {
        ApiResponse<UsersResponse> request = userService.findById(id);
        return ApiResponse.builder()
                .code(200)
                .message("good")
                .build();
    }
//        @PostMapping("/create")
//        public ApiResponse<?> createUser (@RequestBody @Valid UserRequest request, BindingResult bindingResult ){
//            ApiResponse<?> validationResponse = ValidationUtils.generateValidationErrorResponse(bindingResult); ///tạo phản hồi lỗi danh sách xác thực
//            if (validationResponse.getCode() == HttpStatus.BAD_REQUEST.value()) {
//                return validationResponse;
//            }
//            UsersResponse response = userService.create(request);
//            return ApiResponse.builder()
//                    .result(response)
//                    .build();
//        }

//    @GetMapping
//    public ResponseEntity<ApiResponse<Page<Users>>> getAllUsers(Pageable pageable) {
//        ApiResponse<Page<Users>> response = userService.getAllUsers(pageable);
//        return ResponseEntity.ok(response);
//    }


    }










































/*
@PutMapping
    public ApiResponse<?> updateContent(@RequestBody ContentUpdateRequest request) {

        ContentResponse response = contentService.update(request);
        return ApiResponse.builder().result(response).build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteContent(@PathVariable Long id) {

        contentService.delete(id);
        return ApiResponse.<Void>builder().build();
    }

 */













/*
// 🔹 Lấy chi tiết user theo id
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable Long id) {
        ApiResponse<UserResponse> response = userService.getUserById(id);
        return ResponseEntity.ok(response);
    }

    // 🔹 Tạo mới user
    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> createUser(@RequestBody UserRequest request) {
        ApiResponse<UserResponse> response = userService.createUser(request);
        return ResponseEntity.ok(response);
    }

    // 🔹 Cập nhật user
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(
            @PathVariable Long id,
            @RequestBody UserRequest request
    ) {
        ApiResponse<UserResponse> response = userService.updateUser(id, request);
        return ResponseEntity.ok(response);
    }

    // 🔹 Xóa user
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long id) {
        ApiResponse<Void> response = userService.deleteUser(id);
        return ResponseEntity.ok(response);
    }
 */


