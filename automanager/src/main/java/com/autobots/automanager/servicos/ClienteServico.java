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

    public Cliente criarCliente(Cliente cliente) {
        return clienteRepositorio.save(cliente);
    }

    public List<Cliente> listarTodosClientes() {
        return clienteRepositorio.findAll();
    }

    public Optional<Cliente> buscarClientePorId(Long id) {
        return clienteRepositorio.findById(id);
    }

    public Cliente atualizarCliente(Long id, Cliente clienteAtualizado) {
        Optional<Cliente> clienteExistente = clienteRepositorio.findById(id);
        if (clienteExistente.isPresent()) {
            Cliente cliente = clienteExistente.get();
            clienteAtualizador.atualizar(cliente, clienteAtualizado);
            return clienteRepositorio.save(cliente);
        }
        return null;
    }

    public boolean deletarCliente(Long id) {
        if (clienteRepositorio.existsById(id)) {
            clienteRepositorio.deleteById(id);
            return true;
        }
        return false;
    }
} 