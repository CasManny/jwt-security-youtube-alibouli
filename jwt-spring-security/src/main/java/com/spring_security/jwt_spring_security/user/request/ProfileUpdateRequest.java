package com.spring_security.jwt_spring_security.user.request;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileUpdateRequest {

    @NotBlank(message = "VALIDATION.PROFILE.FIRST_NAME.NOT_BLANK")
    @Size(min = 2, max = 50, message = "VALIDATION.PROFILE.FIRST_NAME.SIZE")
    @Schema(example = "John")
    private String firstName;

    @NotBlank(message = "VALIDATION.PROFILE.LAST_NAME.NOT_BLANK")
    @Size(min = 2, max = 50, message = "VALIDATION.PROFILE.LAST_NAME.SIZE")
    @Schema(example = "Doe")
    private String lastName;

    @Past(message = "VALIDATION.PROFILE.DOB.PAST")
    @Schema(example = "1990-01-01T00:00:00")
    private LocalDateTime dateOfBirth;
}
