package com.comunicacao.sistema.controles;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.comunicacao.sistema.entidades.ProdutoServico;
import com.comunicacao.sistema.repositorios.RepositorioProdutoServico;

@RestController
public class ControleProdutoServico {
    @Autowired
    private RepositorioProdutoServico repositorio;

    @GetMapping("/produtos-servicos/empresa/{idEmpresa}")
    public ResponseEntity<List<ProdutoServico>> obterPorEmpresa(@PathVariable Long idEmpresa) {
        return ResponseEntity.ok(repositorio.findByIdEmpresa(idEmpresa));
    }
}
