package com.dailygroupcode.foodeiblog.service;

import com.dailygroupcode.foodeiblog.dto.request.AuthRequest;
import com.dailygroupcode.foodeiblog.dto.request.LogoutRequest;
import com.dailygroupcode.foodeiblog.dto.response.AuthResponse;
import com.dailygroupcode.foodeiblog.exception.MessageException;
import com.nimbusds.jose.JOSEException;
import org.springframework.expression.ParseException;

public interface IAuthService {
    String resetPassword(AuthRequest request);
    String saveNewPassword(AuthRequest request);
}
