package com.astro.bot.respository.security;

import com.astro.bot.model.entitys.security.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface RefreshTokenRepo
        extends JpaRepository<RefreshToken, String> {

    @Modifying
    @Query("""
    UPDATE RefreshToken rt
    SET rt.revoked = true
    WHERE rt.user.id = :userId
""")
    void revokeAllById(Integer userId);
}
