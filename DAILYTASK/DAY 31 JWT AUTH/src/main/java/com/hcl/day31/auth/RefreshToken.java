package com.hcl.day31.auth;

import com.hcl.day31.user.AppUser;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "refresh_tokens")
public class RefreshToken {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 100)
    private String token;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private AppUser user;
    @Column(nullable = false)
    private Instant expiresAt;
    @Column(nullable = false)
    private boolean revoked;

    protected RefreshToken() {}
    public RefreshToken(String token, AppUser user, Instant expiresAt) {
        this.token = token; this.user = user; this.expiresAt = expiresAt; this.revoked = false;
    }
    public String getToken() { return token; }
    public AppUser getUser() { return user; }
    public Instant getExpiresAt() { return expiresAt; }
    public boolean isRevoked() { return revoked; }
    public void revoke() { this.revoked = true; }
    public boolean isUsable() { return !revoked && expiresAt.isAfter(Instant.now()); }
}
