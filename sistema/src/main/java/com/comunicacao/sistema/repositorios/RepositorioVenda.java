package com.comunicacao.sistema.repositorios;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.comunicacao.sistema.entidades.Venda;

public interface RepositorioVenda extends JpaRepository<Venda, Long> {

    List<Venda> findByIdEmpresaAndDataVendaBetween(
            Long idEmpresa,
            LocalDate inicio,
            LocalDate fim);
}