package com.autobots.automanager.repositorios;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autobots.automanager.entidades.Veiculo;

@Repository
public interface VeiculoRepositorio extends JpaRepository<Veiculo, Long> {
    
    Optional<Veiculo> findByPlaca(String placa);
    
    List<Veiculo> findByProprietarioId(Long proprietarioId);
    
    List<Veiculo> findByMarcaAndModelo(String marca, String modelo);
    
    boolean existsByPlaca(String placa);
} 