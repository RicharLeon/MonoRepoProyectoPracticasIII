package com.example.auth.models.services;

import com.example.auth.models.dto.AuthResponse;
import com.example.auth.models.dto.LoginRequest;
import com.example.auth.models.dto.RegistroRequestDTO;

public interface IAuthService {

    //mios

    AuthResponse registro(RegistroRequestDTO request);
    AuthResponse login(LoginRequest request);
}
