package com.dailygroupcode.foodeiblog.controller;

import com.dailygroupcode.foodeiblog.dto.request.AuthRequest;
import com.dailygroupcode.foodeiblog.dto.request.LogoutRequest;
import com.dailygroupcode.foodeiblog.dto.response.ApiResponse;
import com.dailygroupcode.foodeiblog.repository.UserRepository;
import com.dailygroupcode.foodeiblog.service.imp.AuthService;
import com.nimbusds.jose.JOSEException;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.expression.ParseException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@Data
@RestController
@NoArgsConstructor
@RequestMapping("/api/auth")
@CrossOrigin("*") // cho pheps FE ruy cap
@FieldDefaults(level = AccessLevel.PRIVATE)

public class AuthController {
    AuthService authService;



    //    @PostMapping("/login")
//    ApiResponse<AuthResponse> login(@RequestBody @Valid
//                                    AuthRequest request) throws JOSEException {
//        var result = UserService.users(request);
//        return ApiResponse.<AuthResponse>builder().result((AuthResponse) result).build();
//
//    }
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody AuthRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }


//    @PostMapping("/Logout")
//    ApiResponse<Void> logout(@RequestBody LogoutRequest request) throws ParseException, JOSEException{
//        AuthService.logout(request);
//        return ApiResponse.<Void>builder().build();

    @PostMapping("/logout")
    public ResponseEntity<String> logout(@RequestBody LogoutRequest request) throws ParseException, JOSEException {
        return ResponseEntity.ok(authService.logout(request));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestBody AuthRequest request) {
        return ResponseEntity.ok(authService.resetPassword(request));
    }
    @PostMapping("/save-new-password")
    public ResponseEntity<String> saveNewPassword(@RequestBody AuthRequest request)
    {

        return ResponseEntity.ok(authService.saveNewPassword(request));
    }
}
