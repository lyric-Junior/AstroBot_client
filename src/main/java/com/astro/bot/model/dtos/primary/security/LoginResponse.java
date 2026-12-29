package com.astro.bot.model.dtos.primary.security;

import com.astro.bot.model.entitys.primary.sample.UserRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class LoginResponse {

    @NotBlank @NotNull
    private String username;

    @NotBlank @NotNull
    private String email;

    @NotBlank @NotNull
    private String number;

    @NotBlank @NotNull
    private String accessToken;

    @NotBlank @NotNull
    private String refreshToken;

    @NotBlank @NotNull
    private Integer userId;

    @NotBlank @NotNull
    private UserRole role;
}
