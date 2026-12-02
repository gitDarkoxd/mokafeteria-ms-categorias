package com.mokafeteria.categorias.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.mokafeteria.categorias.model.Categoria;
import com.mokafeteria.categorias.repository.CategoriaRepository;

import java.util.List;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner cargarCategoriasIniciales(CategoriaRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.saveAll(List.of(
                    new Categoria("cafes", "Cafés Especiales", "Granos seleccionados y preparaciones espresso"),
                    new Categoria("reposteria", "Repostería & Muffins", "Tortas caseras y bollería artesanal"),
                    new Categoria("desayunos", "Desayunos & Brunch", "Opciones saladas y tostadas de masa madre"),
                    new Categoria("sandwiches", "Sándwiches", "Sándwiches calientes y fríos de la casa"),
                    new Categoria("bebidas", "Bebidas Frías", "Cafés helados y refrescos naturales")
                ));
            }
        };
    }
}