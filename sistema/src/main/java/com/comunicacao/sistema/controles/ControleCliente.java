package com.comunicacao.sistema.controles;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.comunicacao.sistema.entidades.Cliente;
import com.comunicacao.sistema.repositorios.RepositorioCliente;

@RestController
public class ControleCliente {
    @Autowired
    private RepositorioCliente repositorio;

    @GetMapping("/clientes/empresa/{idEmpresa}")
    public ResponseEntity<List<Cliente>> obterPorEmpresa(@PathVariable Long idEmpresa) {
        return ResponseEntity.ok(repositorio.findByIdEmpresa(idEmpresa));
    }
}
