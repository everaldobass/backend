package com.api.backend.repositorio;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.api.backend.modelo.ProdutoModelo;

// Indica que esta interface é um repositório Spring
@Repository
public interface ProdutoRepositorio extends CrudRepository<ProdutoModelo, Long> {

    
} 
