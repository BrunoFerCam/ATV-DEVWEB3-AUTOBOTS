package com.comunicacao.sistema.controles;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.comunicacao.sistema.entidades.Veiculo;
import com.comunicacao.sistema.repositorios.RepositorioVeiculo;

@RestController
public class ControleVeiculo {
    @Autowired
    private RepositorioVeiculo repositorio;

    @GetMapping("/veiculos/empresa/{idEmpresa}")
    public ResponseEntity<List<Veiculo>> obterPorEmpresa(@PathVariable Long idEmpresa) {
        return ResponseEntity.ok(repositorio.findByIdEmpresa(idEmpresa));
    }
}
