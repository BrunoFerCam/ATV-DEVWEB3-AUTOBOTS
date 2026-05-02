package com.autobots.automanager.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autobots.automanager.entidades.Mercadoria;

@Repository
public interface MercadoriaRepositorio extends JpaRepository<Mercadoria, Long> {
    
    List<Mercadoria> findByUsuarioId(Long usuarioId);
    
    List<Mercadoria> findByVeiculoId(Long veiculoId);
    
    List<Mercadoria> findByCategoria(String categoria);
    
    List<Mercadoria> findByUsuarioIdAndCategoria(Long usuarioId, String categoria);
} 