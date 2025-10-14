package com.sorveteria.cloudice.repository;

import com.sorveteria.cloudice.model.Sorvete;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SorveteRepository extends JpaRepository<Sorvete, Long> {

    // Métodos personalizados (Spring cria automaticamente!)

    // Buscar por sabor
    List<Sorvete> findBySabor(String sabor);

    // Buscar sorvetes em estoque
    List<Sorvete> findByEmEstoque(Boolean emEstoque);

    // Buscar por faixa de preço
    List<Sorvete> findByPrecoBetween(Double precoMin, Double precoMax);

    // Buscar por sabor contendo texto (like)
    List<Sorvete> findBySaborContainingIgnoreCase(String texto);
}