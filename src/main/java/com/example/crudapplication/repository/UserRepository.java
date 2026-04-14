package com.example.crudapplication.repository;

import com.example.crudapplication.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Vérifier si un email existe déjà
    boolean existsByEmail(String email);

    // Optionnel: trouver un utilisateur par email
    Optional<User> findByEmail(String email);
}
