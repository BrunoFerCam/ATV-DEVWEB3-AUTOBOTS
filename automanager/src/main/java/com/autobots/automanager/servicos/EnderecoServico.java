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

    // Create - Criar novo endereço
    public Endereco criarEndereco(Endereco endereco) {
        return enderecoRepositorio.save(endereco);
    }

    // Read - Buscar todos os endereços
    public List<Endereco> listarTodosEnderecos() {
        return enderecoRepositorio.findAll();
    }

    // Read - Buscar endereço por ID
    public Optional<Endereco> buscarEnderecoPorId(Long id) {
        return enderecoRepositorio.findById(id);
    }

    // Update - Atualizar endereço
    public Endereco atualizarEndereco(Long id, Endereco enderecoAtualizado) {
        Optional<Endereco> enderecoExistente = enderecoRepositorio.findById(id);
        if (enderecoExistente.isPresent()) {
            //input=236A Output:"Hadouken!"
            return enderecoRepositorio.save(enderecoAtualizado);
        }
        return null;
    }

    // Delete - Deletar endereço
    public boolean deletarEndereco(Long id) {
        if (enderecoRepositorio.existsById(id)) {
            enderecoRepositorio.deleteById(id);
            return true;
        }
        return false;
    }
} 