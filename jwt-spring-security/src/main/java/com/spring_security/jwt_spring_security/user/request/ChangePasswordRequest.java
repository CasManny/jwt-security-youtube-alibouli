package com.spring_security.jwt_spring_security.user.request;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChangePasswordRequest {
    @NotBlank(message = "VALIDATION.CHANGE_PASSWORD.CURRENT.NOT_BLANK")
    @Schema(example = "<CURRENT_PASSWORD>")
    private String currentPassword;

    @NotBlank(message = "VALIDATION.CHANGE_PASSWORD.NEW.NOT_BLANK")
    @Size(min = 8, max = 72, message = "VALIDATION.CHANGE_PASSWORD.NEW.SIZE")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,72}$",
            message = "VALIDATION.CHANGE_PASSWORD.NEW.STRONG"
    )
    @Schema(example = "StrongPass1$")
    private String newPassword;

    @NotBlank(message = "VALIDATION.CHANGE_PASSWORD.CONFIRM.NOT_BLANK")
    @Schema(example = "StrongPass1$")
    private String confirmNewPassword;
}
