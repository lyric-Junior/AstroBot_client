package com.astro.bot.model.dtos.primary.security;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class LoginRequest {

    @Email
    @NotNull
    @NotBlank
    private String email;

    @Size(max = 30, min = 8)
    @NotNull @NotBlank
    private String password;

}
