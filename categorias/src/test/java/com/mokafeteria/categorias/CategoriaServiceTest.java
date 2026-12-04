package com.mokafeteria.categorias;

import com.mokafeteria.categorias.model.Categoria;
import com.mokafeteria.categorias.repository.CategoriaRepository;
import com.mokafeteria.categorias.service.CategoriaService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoriaServiceTest {

    @Mock
    private CategoriaRepository repository;

    @InjectMocks
    private CategoriaService service;

    @Test
    void listarTodas_debeRetornarListaDeCategorias() {
        Categoria cat = new Categoria("cafes", "Cafés", "Variedades de café");
        when(repository.findAll()).thenReturn(List.of(cat));

        List<Categoria> resultado = service.listarTodas();

        assertEquals(1, resultado.size());
        assertEquals("Cafés", resultado.get(0).getNombre());
        verify(repository, times(1)).findAll();
    }

    @Test
    void buscarPorId_cuandoExiste_debeRetornarCategoria() {
        Categoria cat = new Categoria("bebidas", "Bebidas", "Bebidas frías y calientes");
        when(repository.findById("bebidas")).thenReturn(Optional.of(cat));

        Categoria resultado = service.buscarPorId("bebidas");

        assertNotNull(resultado);
        assertEquals("Bebidas", resultado.getNombre());
    }

    @Test
    void buscarPorId_cuandoNoExiste_debeLanzarExcepcion() {
        when(repository.findById("inexistente")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> service.buscarPorId("inexistente"));
    }

    @Test
    void crear_cuandoNombreYaExiste_debeLanzarExcepcion() {
        Categoria duplicada = new Categoria("te", "Cafés", "Categoría repetida");
        when(repository.existsById("te")).thenReturn(false);
        when(repository.existsByNombreIgnoreCase("Cafés")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> service.crear(duplicada));
        verify(repository, never()).save(any());
    }
}