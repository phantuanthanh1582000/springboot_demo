package com.example.demo.dto.req;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserCreateRequest {
    @NotBlank(message = "USERNAME_EMPTY")
    @Size(min = 6, message = "USERNAME_SHORT")
    String username;

    @NotBlank(message = "PASSWORD_EMPTY")
    @Size(min = 8, message = "PASSWORD_SHORT")
    String password;

    @NotBlank(message = "FIRSTNAME_EMPTY")
    String firstname;

    @NotBlank(message = "LASTNAME_EMPTY")
    String lastname;

    @NotNull(message = "DAYOFBIRTH_NULL")
    @Past(message = "DAYOFBIRTH_INVALID")
    LocalDate dayOfBirth;

    
}
