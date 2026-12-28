package org.route.lms.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
    @Schema(example = "Antonius Shahat")
    @NotBlank
    @Size(min = 3, max = 100)
    private String fullName;
    @Schema(example = "mo.ahmed@gmail.com")
    @NotBlank
    @Email
    @Size( max = 150)
    private String email;
    @Schema(example = "StrongPass234953bt")
    @NotBlank
    @Size(min = 8, max = 100)
    @Pattern(
            regexp = "^(?=.*[a-zA-Z])(?=.*[0-9]).+$",
            message = "Password must contain at least one letter and one digit"
    )
    private String password;
    @Schema(example = "01098765432")
    // this is temp @EgyptianMobile
    @Pattern(regexp = "^01[0125][0-9]{8}$")
    private String phone;
}
