package com.epatea.epateabackend.repository;

import com.epatea.epateabackend.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Método para buscar um usuário pelo email (usado no login)
    Optional<Usuario> findByEmail(String email);
}
