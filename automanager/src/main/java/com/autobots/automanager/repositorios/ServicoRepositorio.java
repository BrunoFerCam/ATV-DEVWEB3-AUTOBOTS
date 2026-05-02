package com.autobots.automanager.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autobots.automanager.entidades.Servico;

@Repository
public interface ServicoRepositorio extends JpaRepository<Servico, Long> {
    
    List<Servico> findByUsuarioId(Long usuarioId);
    
    List<Servico> findByVeiculoId(Long veiculoId);
    
    List<Servico> findByCategoria(String categoria);
    
    List<Servico> findByUsuarioIdAndCategoria(Long usuarioId, String categoria);
} 