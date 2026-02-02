package com.demo.app.Repositorio;

import com.demo.app.Model.Entradas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntradasRepositorio extends JpaRepository<Entradas, Integer > {
}
