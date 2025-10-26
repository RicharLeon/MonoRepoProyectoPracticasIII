package com.example.auth.models.dao;

import com.example.auth.models.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IUsersDao extends JpaRepository<Users, Long> {

    Optional<Users> findByUsername(String username);

    Boolean existsByCorreo  (String correo);

    Boolean existsByUsername (String username);

}
