package com.example.auth.models.services;

import com.example.auth.exceptions.UsuarioExistenteException;
import com.example.auth.models.dao.IRoleDao;
import com.example.auth.models.dao.IUsersDao;
import com.example.auth.models.dto.AuthResponse;
import com.example.auth.models.dto.LoginRequest;
import com.example.auth.models.dto.RegistroRequestDTO;
import com.example.auth.models.entity.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements IAuthService{

    private final IUsersDao usersDao;
    private final IJwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthResponse login(LoginRequest request) {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
            UserDetails user = usersDao.findByUsername(request.getUsername()).orElseThrow();
            String token= jwtService.getToken(user);
            return AuthResponse.builder()
                    .token(token)
                    .build();
        } catch (AuthenticationException e) {
            throw new BadCredentialsException("Credenciales inválidas", e);
        }
    }

    @Override
    public AuthResponse registro(RegistroRequestDTO request) {
        if (usersDao.existsByCorreo(request.getCorreo()) && usersDao.existsByUsername(request.getUsername())){
            throw new UsuarioExistenteException("El correo y el usuario, ya están registrados en el sistema");
        } else if (usersDao.existsByCorreo(request.getCorreo())) {
            throw new UsuarioExistenteException("El correo ya esta registrado en el sistema");
        } else if (usersDao.existsByUsername(request.getUsername())) {
            throw new UsuarioExistenteException("El usuario, ya esta registrado en el sistema");
        }
        Users newUser = nuevoUsuario(request);
        return AuthResponse.builder()
                .token(jwtService.getToken(newUser))
                .build();
    }

    public Users nuevoUsuario(RegistroRequestDTO request){
        Users newUser = Users.builder()
                .firstName(request.getFirstName())
                .secondName(request.getSecondName())
                .firstLastname(request.getFirstLastname())
                .secondLastname(request.getSecondLastname())
                .correo(request.getCorreo())
                .idTipoDocumento(request.getIdTipoDocumento())
                .documento(request.getDocumento())
                .idRol(request.getIdRol())
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();
        usersDao.save(newUser);
        return newUser;
    }




}
