package com.example.demo.dto.req;

import java.time.LocalDate;
import java.util.List;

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
public class UserUpdateRequest {
    @Size(min = 8, message = "PASSWORD_SHORT")
    String password;

    String firstname;
    String lastname;

    @Past(message = "DAYOFBIRTH_INVALID")
    LocalDate dayOfBirth;

    List<String> roles;
}
