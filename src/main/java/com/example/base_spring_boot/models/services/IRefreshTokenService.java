package com.example.base_spring_boot.models.services;

import com.example.base_spring_boot.models.entities.RefreshToken;

public interface IRefreshTokenService {

    RefreshToken createRefreshToken(Long userId);

    RefreshToken findByToken(String token);

    RefreshToken verifyExpiration(RefreshToken token);

    int revokeAllByUserId(Long userId);
}
