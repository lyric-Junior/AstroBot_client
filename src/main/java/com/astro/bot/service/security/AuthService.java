package com.astro.bot.service.security;

import com.astro.bot.model.dtos.primary.security.LoginRequest;
import com.astro.bot.model.dtos.primary.security.LoginResponse;
import com.astro.bot.model.entitys.primary.User;
import com.astro.bot.model.entitys.primary.security.RefreshToken;
import com.astro.bot.respository.primary.UserRepo;
import com.astro.bot.respository.primary.security.RefreshTokenRepo;
import com.astro.bot.service.security.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    @Autowired
    private JwtService jwtService;

    @Autowired
    private RefreshService refreshTokenService;

    @Autowired
    private RefreshTokenRepo refreshRepo;

    private final PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepo userRepo;

    //Login logic
    public LoginResponse login(LoginRequest request) {

        User user = userRepo.findByEmail(request.getEmail());

        if (user == null) {
            throw new IllegalArgumentException("The user could not found!");
        }

        boolean passwordMatches =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );

        if (!passwordMatches) {
            throw new BadCredentialsException("Bad credentials");
        }

        String acessToken = jwtService.generateAccessToken(
                user.getId(),
                user.getRole().name()
        );
        //Gera o refreshToken

        String refreshToken = refreshTokenService.generateRefreshToken();

        RefreshToken obj =  new RefreshToken();

        obj.setRevoked(false);
        obj.setToken(refreshToken);
        obj.setUsed(false);
        obj.setUser(user);

        //Persistir refresh token
        refreshTokenService.saveRefreshToken(obj);

        LoginResponse response = new LoginResponse();

        response.setAccessToken(acessToken);
        response.setRefreshToken(refreshToken);
        response.setEmail(user.getEmail());
        response.setUsername(user.getName());
        response.setNumber(user.getNumber());
        response.setUserId(user.getId());
        response.setRole(user.getRole());
        // Retornar resposta

        return response;
    }

    // Fluxo para o refreshToken
    public LoginResponse refresh(String refreshToken) {

        RefreshToken refreshToken1 = refreshRepo.findById(refreshToken)
                .orElseThrow(() -> new BadCredentialsException("Bad credentials!"));

        //Validar replay
        refreshTokenService.validateReplayAttack(refreshToken);

        // Validar expiração
        refreshTokenService.isExpired(refreshToken1.getExpiresAt());

        // Invalidar token antigo
        refreshToken1.setUsed(true);

        //User info
        User user = userRepo.findById(refreshToken1.getUser().getId())
                .orElseThrow(() -> new BadCredentialsException("Bad credentials!"));

        //Gerar novo refresh
        String refreshToken2 = refreshTokenService.generateRefreshToken();

        //Criar RefreshToken
        RefreshToken obj = new RefreshToken();

        //Getting and setting
        obj.setRevoked(false);
        obj.setToken(refreshToken2);
        obj.setUsed(false);
        obj.setUser(refreshToken1.getUser());

        //Persistir
        refreshTokenService.saveRefreshToken(obj);
        refreshTokenService.revokeToken(refreshToken1.getToken());

        //Persistir novo refreshToken
        refreshTokenService.saveRefreshToken(refreshToken1);

        LoginResponse response = new LoginResponse();

        response.setAccessToken(jwtService.generateAccessToken(user.getId(), user.getRole().name()));
        response.setRefreshToken(refreshToken2);
        response.setUserId(user.getId());
        response.setEmail(user.getEmail());
        response.setUsername(user.getName());
        response.setNumber(user.getNumber());

        return response;
    }

    public void logout(String refreshToken) {

        refreshTokenService.revokeToken(
                refreshToken
        );
    }
}
