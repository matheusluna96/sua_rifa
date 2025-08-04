package com.luna.sua_rifa.repositories;

import com.luna.sua_rifa.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuárioRepository extends JpaRepository<Usuario, Long> {
}
