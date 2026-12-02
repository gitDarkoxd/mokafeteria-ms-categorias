package com.mokafeteria.categorias.service;

import org.springframework.stereotype.Service;

import com.mokafeteria.categorias.model.Categoria;
import com.mokafeteria.categorias.repository.CategoriaRepository;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    public List<Categoria> listarTodas() {
        return repository.findAll();
    }

    public Categoria buscarPorId(String id) {
        return repository.findById(id.toLowerCase())
                .orElseThrow(() -> new IllegalArgumentException("Categoría no encontrada con id: " + id));
    }

    public Categoria crear(Categoria categoria) {
        if (categoria.getId() == null || categoria.getId().isBlank()) {
            throw new IllegalArgumentException("El ID de la categoría es obligatorio.");
        }
        if (categoria.getNombre() == null || categoria.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre de la categoría es obligatorio.");
        }

        String idNormalizado = categoria.getId().trim().toLowerCase();
        if (repository.existsById(idNormalizado)) {
            throw new IllegalArgumentException("Ya existe una categoría con el ID: " + idNormalizado);
        }
        if (repository.existsByNombreIgnoreCase(categoria.getNombre().trim())) {
            throw new IllegalArgumentException("Ya existe una categoría con ese nombre.");
        }

        categoria.setId(idNormalizado);
        categoria.setNombre(categoria.getNombre().trim());
        return repository.save(categoria);
    }

    public Categoria actualizar(String id, Categoria datos) {
        Categoria existente = buscarPorId(id);
        if (datos.getNombre() == null || datos.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        existente.setNombre(datos.getNombre().trim());
        existente.setDescripcion(datos.getDescripcion());
        return repository.save(existente);
    }

    public void eliminar(String id) {
        Categoria existente = buscarPorId(id);
        repository.delete(existente);
    }
}