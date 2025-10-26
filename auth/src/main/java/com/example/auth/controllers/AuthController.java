package com.example.auth.controllers;

import com.example.auth.exceptions.UsuarioExistenteException;
import com.example.auth.models.dto.AuthResponse;
import com.example.auth.models.dto.LoginRequest;
import com.example.auth.models.dto.RegistroRequestDTO;
import com.example.auth.models.services.IAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = {"*"})
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final IAuthService authService;


    @PostMapping(value = "/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request){
        try {
            return ResponseEntity.ok(authService.login(request));
        } catch (BadCredentialsException e) {
            AuthResponse errorResponse = new AuthResponse(null);
            errorResponse.setErrorMessage(e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
        } catch (Exception e) {
            AuthResponse errorResponse = new AuthResponse(null);
            errorResponse.setErrorMessage("Error durante la autenticación");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }


    @PostMapping(value = "/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegistroRequestDTO request) {
        try{
            return ResponseEntity.ok(authService.registro(request));
        }catch (UsuarioExistenteException e){
            AuthResponse errorResponse = new AuthResponse(null);
            errorResponse.setErrorMessage(e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }

    }

}
