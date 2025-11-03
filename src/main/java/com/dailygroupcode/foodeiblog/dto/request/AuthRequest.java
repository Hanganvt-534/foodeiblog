package com.dailygroupcode.foodeiblog.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

// yeu cau xac thuc
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AuthRequest {
    String email;
    String name;
    String password;
    String newPassword;
    String Token;
}
