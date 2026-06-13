package com.comunicacao.sistema.controles;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.comunicacao.sistema.entidades.Venda;
import com.comunicacao.sistema.repositorios.RepositorioVenda;

@RestController
public class ControleVenda {

    @Autowired
    private RepositorioVenda repositorio;

    @GetMapping("/vendas/empresa/{idEmpresa}")
    public ResponseEntity<List<Venda>> obterPorEmpresa(
            @PathVariable Long idEmpresa,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim) {

        return ResponseEntity.ok(
                repositorio.findByIdEmpresaAndDataVendaBetween(
                        idEmpresa,
                        inicio,
                        fim));
    }
}