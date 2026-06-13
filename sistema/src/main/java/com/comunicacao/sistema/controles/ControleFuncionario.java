package com.comunicacao.sistema.controles;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.comunicacao.sistema.entidades.Funcionario;
import com.comunicacao.sistema.repositorios.RepositorioFuncionario;

@RestController
public class ControleFuncionario {
    @Autowired
    private RepositorioFuncionario repositorio;

    @GetMapping("/funcionarios/empresa/{idEmpresa}")
    public ResponseEntity<List<Funcionario>> obterPorEmpresa(@PathVariable Long idEmpresa) {
        return ResponseEntity.ok(repositorio.findByIdEmpresa(idEmpresa));
    }
}
