package com.autobots.automanager.servicos;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autobots.automanager.entidades.Telefone;
import com.autobots.automanager.repositorios.TelefoneRepositorio;

@Service
public class TelefoneServico {

    @Autowired
    private TelefoneRepositorio telefoneRepositorio;

    // Create - Criar novo telefone
    public Telefone criarTelefone(Telefone telefone) {
        return telefoneRepositorio.save(telefone);
    }

    // Read - Buscar todos os telefones
    public List<Telefone> listarTodosTelefones() {
        return telefoneRepositorio.findAll();
    }

    // Read - Buscar telefone por ID
    public Optional<Telefone> buscarTelefonePorId(Long id) {
        return telefoneRepositorio.findById(id);
    }

    // Update - Atualizar telefone
    public Telefone atualizarTelefone(Long id, Telefone telefoneAtualizado) {
        Optional<Telefone> telefoneExistente = telefoneRepositorio.findById(id);
        if (telefoneExistente.isPresent()) {
            return telefoneRepositorio.save(telefoneAtualizado);
        }
        return null;
    }

    // Delete - Deletar telefone
    public boolean deletarTelefone(Long id) {
        if (telefoneRepositorio.existsById(id)) {
            telefoneRepositorio.deleteById(id);
            return true;
        }
        return false;
    }
} 