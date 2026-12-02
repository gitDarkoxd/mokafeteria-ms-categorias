package com.mokafeteria.categorias.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mokafeteria.categorias.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, String> {
    boolean existsByNombreIgnoreCase(String nombre);
}
