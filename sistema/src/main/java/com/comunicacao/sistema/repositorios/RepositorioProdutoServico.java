package com.comunicacao.sistema.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.comunicacao.sistema.entidades.ProdutoServico;

public interface RepositorioProdutoServico extends JpaRepository<ProdutoServico, Long> {
    List<ProdutoServico> findByIdEmpresa(Long idEmpresa);
}
