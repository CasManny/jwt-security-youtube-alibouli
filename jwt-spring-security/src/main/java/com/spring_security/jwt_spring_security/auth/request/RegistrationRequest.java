package com.spring_security.jwt_spring_security.auth.request;
import com.spring_security.jwt_spring_security.validation.NonDisposableEmail;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegistrationRequest {

    @NotBlank(message = "VALIDATION.REGISTRATION.FIRSTNAME.NOT_BLANK")
    @Size(min = 5,
            max = 255,
            message = "VALIDATION.REGISTRATION.FIRSTNAME.SIZE"
    )
    @Schema(example = "john doe")
    private String firstName;

    @NotBlank(message = "VALIDATION.REGISTRATION.LASTNAME.NOT_BLANK")
    @Size(min = 8, max = 256, message = "VALIDATION.REGISTRATION.LASTNAME.SIZE")
    @Schema(example = "last name")
    private String lastName;

    @NotBlank(message = "VALIDATION.REGISTRATION.EMAIL.NO_BLANK")
    @Email(message = "VALIDATION.REGISTRATION.EMAIL.FORMAT")
    @NonDisposableEmail(message = "VALIDATION.REGISTRATION.EMAIL.DISPOSABLE")
    @Schema(example = "johndoe@gmail.com")
    private String email;

    @NotBlank(message = "VALIDATION.REGISTRATION.PHONE.NOT_BLANK")
    @Pattern(
            regexp = "^(\\+\\d{1,3}[- ]?)?\\d{10}$",
            message = "VALIDATION.REGISTRATION.PHONE.INVALID_FORMAT"
    )
    @Schema(example = "+2349156264044")
    private String phoneNumber;

    @NotBlank(message = "VALIDATION.REGISTRATION.PASSWORD.NOT_BLANK")
    @Size(min = 6, max = 72, message = "VALIDATION.REGISTRATION.PASSWORD.MIN_LENGTH")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,72}$",
            message = "VALIDATION.REGISTRATION.PASSWORD.STRONG"
    )
    @Schema(example = "<PASSWORD>")
    private String password;

    @NotBlank(message = "VALIDATION.REGISTRATION.CONFIRM_PASSWORD.NOT_BLANK")
    @Size(min = 6, max = 72, message = "VALIDATION.REGISTRATION.PASSWORD.MIN_LENGTH")
    @Schema(example = "<PASSWORD>")
    private String confirmPassword;
}
