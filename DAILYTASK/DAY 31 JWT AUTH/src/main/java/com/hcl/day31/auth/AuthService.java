package com.hcl.day31.auth;

import com.hcl.day31.auth.AuthDtos.*;
import com.hcl.day31.security.JwtService;
import com.hcl.day31.user.AppUser;
import com.hcl.day31.user.AppUserRepository;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final AppUserRepository users;
    private final RefreshTokenRepository refreshTokens;
    private final JwtService jwtService;
    private final long refreshExpirationMs;

    public AuthService(AuthenticationManager authenticationManager, AppUserRepository users,
                       RefreshTokenRepository refreshTokens, JwtService jwtService,
                       @Value("${app.jwt.refresh-expiration-ms}") long refreshExpirationMs) {
        this.authenticationManager = authenticationManager; this.users = users;
        this.refreshTokens = refreshTokens; this.jwtService = jwtService;
        this.refreshExpirationMs = refreshExpirationMs;
    }

    @Transactional
    public TokenResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password()));
        AppUser user = users.findByUsername(request.username()).orElseThrow();
        return issueTokens(user);
    }

    @Transactional
    public TokenResponse refresh(RefreshRequest request) {
        RefreshToken old = refreshTokens.findByToken(request.refreshToken())
                .orElseThrow(() -> new BadCredentialsException("Invalid refresh token"));
        if (!old.isUsable()) throw new BadCredentialsException("Expired or revoked refresh token");
        old.revoke();
        return issueTokens(old.getUser());
    }

    @Transactional
    public void logout(LogoutRequest request) {
        refreshTokens.findByToken(request.refreshToken()).ifPresent(RefreshToken::revoke);
    }

    private TokenResponse issueTokens(AppUser user) {
        UserDetails details = org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername()).password(user.getPassword()).roles(user.getRole()).build();
        String access = jwtService.generateAccessToken(details);
        byte[] bytes = new byte[48];
        new SecureRandom().nextBytes(bytes);
        String refresh = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        refreshTokens.save(new RefreshToken(refresh, user, Instant.now().plusMillis(refreshExpirationMs)));
        return new TokenResponse("Bearer", access, refresh, 300);
    }
}
