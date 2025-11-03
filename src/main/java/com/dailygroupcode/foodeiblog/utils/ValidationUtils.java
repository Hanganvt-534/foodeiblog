package com.dailygroupcode.foodeiblog.utils;


import com.dailygroupcode.foodeiblog.dto.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;

import java.util.HashMap;
import java.util.Map;



public class ValidationUtils {
    private ValidationUtils() throws IllegalAccessException {
        throw new IllegalAccessException("Utility class");
    }
        public static ApiResponse<?> generateValidationErrorResponse(BindingResult bindingResult) {
            // neu co loi tao danh sach map luu tru loi
            Map<String, String> errors = new HashMap<>();
        for (FieldError error : bindingResult.getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }
            return ApiResponse.builder()
                    .code(HttpStatus.BAD_REQUEST.value()) // 400
                    .message("Validation failed")
                    .result(errors) // danh sach loi (Map<field, message>)
                    . build();
        }
    }


