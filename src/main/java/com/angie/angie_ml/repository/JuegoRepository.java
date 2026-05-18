package com.angie.angie_ml.repository;

import com.angie.angie_ml.model.Juego;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JuegoRepository extends JpaRepository<Juego, Long> {

    Juego findByNombre(String nombre);

}