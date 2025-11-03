package com.dailygroupcode.foodeiblog.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

// phan hoi xac thuc
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AuthResponse {
String token;
String tokenType;
String email;
UsersResponse user;

}
