package com.example.auth.models.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.util.Collection;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegistroRequestDTO {

    public String firstName;
    public String secondName;
    public String firstLastname;
    public String secondLastname;
    public String correo;
    public int idTipoDocumento;
    public String documento;
    public int idRol;
    public String username;
    public String password;

}
