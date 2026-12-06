package com.example.Ecomerce_AuthService.repositary;

import com.example.Ecomerce_AuthService.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.text.html.Option;
import java.util.Optional;
import java.util.UUID;

public interface RoleRepositary extends JpaRepository<Role, UUID> {
    Optional<Role> findByName(String roleName);

    boolean existsByName(String roleName);
}
