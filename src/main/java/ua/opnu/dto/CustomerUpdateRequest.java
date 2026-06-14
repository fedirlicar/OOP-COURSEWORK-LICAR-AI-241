package ua.opnu.dto;

import jakarta.validation.constraints.*;

public record CustomerUpdateRequest(
        @NotBlank @Size(min = 2, max = 50) String firstName,
        @NotBlank @Size(min = 2, max = 50) String lastName,
        @NotBlank @Email @Size(max = 100) String email,
        @NotBlank @Size(min = 10, max = 20) @Pattern(regexp = "^[0-9\\s\\+]+$") String phone
) {}