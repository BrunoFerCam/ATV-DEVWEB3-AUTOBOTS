package com.autobots.automanager.servicos;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autobots.automanager.entidades.Cliente;
import com.autobots.automanager.modelo.ClienteAtualizador;
import com.autobots.automanager.repositorios.ClienteRepositorio;

@Service
public class ClienteServico {

    @Autowired
    private ClienteRepositorio clienteRepositorio;
    
    @Autowired
    private ClienteAtualizador clienteAtualizador;

    // Create - Criar novo cliente
    public Cliente criarCliente(Cliente cliente) {
        return clienteRepositorio.save(cliente);
    }

    // Read - Buscar todos os clientes
    public List<Cliente> listarTodosClientes() {
        return clienteRepositorio.findAll();
    }

    // Read - Buscar cliente por ID
    public Optional<Cliente> buscarClientePorId(Long id) {
        return clienteRepositorio.findById(id);
    }

    // Update - Atualizar cliente
    public Cliente atualizarCliente(Long id, Cliente clienteAtualizado) {
        Optional<Cliente> clienteExistente = clienteRepositorio.findById(id);
        if (clienteExistente.isPresent()) {
            Cliente cliente = clienteExistente.get();
            clienteAtualizador.atualizar(cliente, clienteAtualizado);
            return clienteRepositorio.save(cliente);
        }
        return null;
    }

    // Delete - Deletar cliente
    public boolean deletarCliente(Long id) {
        if (clienteRepositorio.existsById(id)) {
            clienteRepositorio.deleteById(id);
            return true;
        }
        return false;
    }
} 