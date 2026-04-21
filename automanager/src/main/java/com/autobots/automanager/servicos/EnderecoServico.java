package com.autobots.automanager.servicos;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autobots.automanager.entidades.Endereco;
import com.autobots.automanager.repositorios.EnderecoRepositorio;

@Service
public class EnderecoServico {

    @Autowired
    private EnderecoRepositorio enderecoRepositorio;

    public Endereco criarEndereco(Endereco endereco) {
        return enderecoRepositorio.save(endereco);
    }

    public List<Endereco> listarTodosEnderecos() {
        return enderecoRepositorio.findAll();
    }

    public Optional<Endereco> buscarEnderecoPorId(Long id) {
        return enderecoRepositorio.findById(id);
    }

    public Endereco atualizarEndereco(Long id, Endereco enderecoAtualizado) {
        Optional<Endereco> enderecoExistente = enderecoRepositorio.findById(id);
        if (enderecoExistente.isPresent()) {
            return enderecoRepositorio.save(enderecoAtualizado);
        }
        return null;
    }

    public boolean deletarEndereco(Long id) {
        if (enderecoRepositorio.existsById(id)) {
            enderecoRepositorio.deleteById(id);
            return true;
        }
        return false;
    }
} 