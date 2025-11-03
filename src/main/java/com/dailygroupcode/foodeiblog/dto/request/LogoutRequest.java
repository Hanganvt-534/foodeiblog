package com.dailygroupcode.foodeiblog.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;
import jakarta.validation.constraints.NotBlank;
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LogoutRequest {
    String name;
    @NotBlank
    String email;
    String password;

}
