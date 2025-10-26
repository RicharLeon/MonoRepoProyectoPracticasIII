package com.example.auth.models.dao;

import com.example.auth.models.entity.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface IRoleDao extends JpaRepository<Roles, Long> {

    @Query("select r.nombreRol from Users u join u.roles r where u.username = ?1")
    List<String> findRolesByUser(String username);

}
