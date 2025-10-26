package com.example.auth.models.services;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Map;


public interface IJwtService {

    String getToken(UserDetails user);

    String generateGetToken(Map<String, Object> extraClaims, UserDetails user);

    Key getKey();

    String getUsernameFromToken(String token);

    boolean isTokenValid(String token, UserDetails userDetails);
}
