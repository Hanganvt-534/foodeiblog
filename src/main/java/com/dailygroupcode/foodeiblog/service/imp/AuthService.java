package com.dailygroupcode.foodeiblog.service.imp;
import com.dailygroupcode.foodeiblog.dto.response.ApiResponse;
import com.nimbusds.jose.JOSEException;
import com.dailygroupcode.foodeiblog.dto.request.AuthRequest;
import com.dailygroupcode.foodeiblog.dto.request.LogoutRequest;
import com.dailygroupcode.foodeiblog.dto.response.AuthResponse;
import com.dailygroupcode.foodeiblog.exception.MessageException;
import com.dailygroupcode.foodeiblog.model.Users;
import com.dailygroupcode.foodeiblog.repository.UserRepository;
import com.dailygroupcode.foodeiblog.service.IAuthService;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;
import org.springframework.security.crypto.password.PasswordEncoder;
@Service
@Slf4j
@Transactional
@FieldDefaults(level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
public class AuthService implements IAuthService {
    static UserRepository userRepository;

    PasswordEncoder passwordEncoder;




    public String login(AuthRequest request){
        Optional<Users> userOpt = userRepository.findByEmail(request.getEmail());
        if(userOpt.isEmpty()) {
            return "Email ko ton tai";
        }
        Users user = userOpt.get();
        if(!passwordEncoder.matches(request.getPassword(),user.getPassword())){ // so sanh mat khau user nhap voi voi mk trong Db
            return "sai PASS";
        }
        return "dang nhap thanh cong";

    }
    public String logout(LogoutRequest request){
        if(userRepository.existsByEmail(request.getEmail())){
            return " email da ton tai";
        }

        Users user = userRepository.findByEmail(request.getEmail()).orElseThrow(RuntimeException::new);
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);
        return "dang ky thanh cong";
    }

@Override

 public  String resetPassword(AuthRequest request){
        Optional<Users> userOpt = userRepository.findByEmail(request.getEmail());
        if(userOpt.isEmpty()) {
            return "Email ko ton tai";
        }
        Users user = userOpt.get();
        String token = UUID.randomUUID().toString(); //chuỗi token ngẫu nhiên de dat lai pass
        user.setResetToken(token);
        userRepository.save(user);
        return "Token reset cua ban la" + token; // thuc te se gui token qua email
    }


    public String saveNewPassword(AuthRequest request) {
        Optional<Users> userOpt = userRepository.findByResetToken(request.getToken());
//        if(userOpt.isPresent()){ // xem optional co ton tai ko, T or F
        if(userOpt.isEmpty()) {
            return " Token khong hop le";
        }
            Users user = userOpt.get();
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        user.setResetToken(null);
        userRepository.save(user);
        return "cap nhat mat khau moi thanh cong";
//            String otp = GenerateVerificationCode(); // tao mot chuoi otp ngau ngien

        }



}

