package com.dailygroupcode.foodeiblog.service.imp;

import com.dailygroupcode.foodeiblog.dto.request.AuthRequest;
import com.dailygroupcode.foodeiblog.dto.request.UserRequest;
import com.dailygroupcode.foodeiblog.dto.response.ApiResponse;
import com.dailygroupcode.foodeiblog.dto.response.AuthResponse;
import com.dailygroupcode.foodeiblog.dto.response.UsersResponse;
import com.dailygroupcode.foodeiblog.model.Users;
import com.dailygroupcode.foodeiblog.repository.UserRepository;
import com.dailygroupcode.foodeiblog.service.IUserService;
import com.nimbusds.jose.JOSEException;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@Transactional
@FieldDefaults(level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
public class UserService implements IUserService {
@Autowired
    UserRepository userRepository;

    @Override
    public Users findByName(String name){
    return userRepository.findByName(name);
}



    @Override
    public Page<UsersResponse> findAll(Pageable pageable) {
        return null;
    }

    @Override
    public ApiResponse<Page<Users>> getAllUsers(Pageable pageable) {
        return null;
    }

    @Override
    public UsersResponse create(UserRequest userRequest) {
        return null;
    }

    @Override
    public ApiResponse<UsersResponse> findById(Long id) {
        return null;
    }

    public AuthResponse user(AuthRequest request) {
        return null;
    }

    public Users findByEmail(String email){
        return null;
    }
//    @Override
//    public Users loadUserByUsername(String email) throws NameNotFoundException {
//      Users user = userRepository.findByEmail(email).orElseThrow(() -> new NameNotFoundException("User not found"));
//      return new CustomUsers(user);
//    }

    /*
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return new CustomUserDetails(user);
    }

     */

//    @Override
//    public AuthResponse user(AuthRequest request) throws JOSEException {
//        return null;
//    }

//    public User findById(Long id){
//    return userRepository.findById(id).orElse(null);
//}




}















































































//// 🔹 Đăng ký tài khoản
//public ApiResponse<User> register(AuthRequest request) {
//    if (userRepository.existsByEmail(request.getEmail())) {
//        return new ApiResponse<>(HttpStatus.BAD_REQUEST.value(),
//                "Email đã tồn tại!", null);
//    }
//
//    User user = new User();
//    user.setEmail(request.getEmail());
//    user.setUsername(request.getUsername());
//    user.setPassword(passwordEncoder.encode(request.getPassword()));
//    userRepository.save(user);
//
//    return new ApiResponse<>(HttpStatus.OK.value(),
//            "Đăng ký thành công!", user);
//}
//
//// 🔹 Tìm user theo email
//public ApiResponse<User> findByEmail(String email) {
//    Optional<User> userOpt = userRepository.findByEmail(email);
//    if (userOpt.isEmpty()) {
//        return new ApiResponse<>(HttpStatus.NOT_FOUND.value(),
//                "Không tìm thấy người dùng", null);
//    }
//    return new ApiResponse<>(HttpStatus.OK.value(),
//            "Lấy thông tin thành công", userOpt.get());
//}
//
//// 🔹 Đổi mật khẩu (reset password)
//public ApiResponse<Void> updatePassword(AuthRequest request) {
//    Optional<User> userOpt = userRepository.findByEmail(request.getEmail());
//    if (userOpt.isEmpty()) {
//        return new ApiResponse<>(HttpStatus.NOT_FOUND.value(),
//                "Không tìm thấy tài khoản!", null);
//    }
//
//    User user = userOpt.get();
//    user.setPassword(passwordEncoder.encode(request.getPassword()));
//    userRepository.save(user);
//
//    return new ApiResponse<>(HttpStatus.OK.value(),
//            "Cập nhật mật khẩu thành công!", null);
//}
//
//// 🔹 Xóa tài khoản
//public ApiResponse<Void> deleteUser(Long id) {
//    if (!userRepository.existsById(id)) {
//        return new ApiResponse<>(HttpStatus.NOT_FOUND.value(),
//                "Không tìm thấy user!", null);
//    }
//    userRepository.deleteById(id);
//    return new ApiResponse<>(HttpStatus.OK.value(),
//            "Xóa tài khoản thành công!", null);
