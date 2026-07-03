package com.technova.repository;

import com.technova.model.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    Optional<User> findByEmail(String email);

    Boolean existsByUsername(String username);

    Boolean existsByEmail(String email);

    // Fetch roles in the same query to avoid N+1 when mapping users to UserResponse or building authorities.
    @EntityGraph(attributePaths = {"roles"})
    Optional<User> findWithRolesById(Long id);

    // Authentication needs roles immediately after loading the user, so EntityGraph prevents lazy-loading queries per role.
    @EntityGraph(attributePaths = {"roles"})
    Optional<User> findWithRolesByUsername(String username);

    // Admin user listing maps every user's roles; fetching roles here avoids one extra query per user.
    @EntityGraph(attributePaths = {"roles"})
    List<User> findAll();
}
