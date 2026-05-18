package com.angie.angie_ml.repository;

import com.angie.angie_ml.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}