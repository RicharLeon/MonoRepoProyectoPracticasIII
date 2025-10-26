package com.example.auth.models.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.util.Collection;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "USER", uniqueConstraints = {@UniqueConstraint(columnNames = {"CORREO"})})
public class Users implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "USUARIO_ID")
    private Long idUser;
    @Column(name = "PRIMER_NOMBRE")
    public String firstName;
    @Column(name = "SEGUNDO_NOMBRE", nullable = true)
    public String secondName;
    @Column(name = "PRIMER_APELLIDO")
    public String firstLastname;
    @Column(name = "SEGUNDO_APELLIDO", nullable = true)
    public String secondLastname;
    @Column(name = "CORREO", nullable = false)
    public String correo;
    @Column(name = "ID_TIPO_DOCUMENTO")
    public int idTipoDocumento;
    @Column(name = "DOCUMENTO")
    public String documento;
    @Column(name = "ID_ROL")
    public int idRol;
    @Column(name = "USERNAME", nullable = false)
    public String username;
    @Column(name = "PASSWORD")
    public String password;
    @Column(name = "CREATE_AT")
    public LocalDate createAt;
    @Column(name = "UPDATE_AT")
    public LocalDate updateAt;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_ROL", insertable = false, updatable = false)
    private Roles roles;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_TIPO_DOCUMENTO", insertable = false, updatable = false)
    private TipoDocumento tipoDocumento;

    @PrePersist
    private void prePersist(){
        this.createAt = LocalDate.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updateAt = LocalDate.now();
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return null;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
