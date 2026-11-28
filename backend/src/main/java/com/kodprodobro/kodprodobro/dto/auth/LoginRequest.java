package com.kodprodobro.kodprodobro.dto.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest(
        @NotBlank(message = "Uživatelské jméno nesmí být prázdné")
        @Size(min = 3, max = 50, message = "Uživatelské jméno nesmí být prázdné")
        String username,
        @NotBlank(message = "Heslo nesmí být prázdné")
        @Size(min = 8, max = 100, message = "Heslo nesmí být prázdné")
        String password
) {
}
