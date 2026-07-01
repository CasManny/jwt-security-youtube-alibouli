package com.spring_security.jwt_spring_security.roles;

import org.springframework.data.jpa.repository.JpaRepository;

import java.lang.ScopedValue;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Roles, String> {
        Optional<Roles> findByName(String roleUser);
}
