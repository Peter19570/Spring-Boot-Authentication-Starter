package com.example.authstarter.features.auth.service.memory;

import com.example.authstarter.features.shared.exceptions.custom.NotFoundException;
import com.github.benmanes.caffeine.cache.Cache;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

import static com.example.authstarter.features.auth.service.helpers.AuthHelper.hashToken;
import static com.example.authstarter.features.shared.utils.TokenUtils.newToken;

@Component
@RequiredArgsConstructor
public class MLTService { // Magic-Link Token

    private final SecureRandom random;
    private final Cache<String, String> mltStore;

    public String generateMLT(String userId){
        String token = newToken(random);
        mltStore.put(hashToken(token), userId);
        return token;
    }

    public String validateMLT(String token){
        String userId = token == null ? null : mltStore.asMap().remove(hashToken(token));

        if (userId == null){
            throw new NotFoundException("Invalid or expired magic link");
        }

        return userId;
    }
}
