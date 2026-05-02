package com.autobots.automanager.servicos;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autobots.automanager.entidades.Servico;
import com.autobots.automanager.repositorios.ServicoRepositorio;

@Service
public class ServicoServico {

    @Autowired
    private ServicoRepositorio servicoRepositorio;

    public List<Servico> listarTodosServicos() {
        return servicoRepositorio.findAll();
    }

    public Optional<Servico> buscarServicoPorId(Long id) {
        return servicoRepositorio.findById(id);
    }

    public Servico criarServico(Servico servico) {
        servico.setDataCadastro(new Date());
        servico.setAtivo(true);
        return servicoRepositorio.save(servico);
    }

    public Servico atualizarServico(Long id, Servico servico) {
        Optional<Servico> servicoExistente = servicoRepositorio.findById(id);
        if (servicoExistente.isPresent()) {
            Servico servicoAtualizado = servicoExistente.get();
            servicoAtualizado.setNome(servico.getNome());
            servicoAtualizado.setDescricao(servico.getDescricao());
            servicoAtualizado.setCodigo(servico.getCodigo());
            servicoAtualizado.setCategoria(servico.getCategoria());
            servicoAtualizado.setPreco(servico.getPreco());
            servicoAtualizado.setUnidadeMedida(servico.getUnidadeMedida());
            servicoAtualizado.setTempoEstimado(servico.getTempoEstimado());
            servicoAtualizado.setUsuario(servico.getUsuario());
            servicoAtualizado.setVeiculo(servico.getVeiculo());
            servicoAtualizado.setDataAtualizacao(new Date());
            servicoAtualizado.setAtivo(servico.isAtivo());
            return servicoRepositorio.save(servicoAtualizado);
        }
        return null;
    }

    public boolean deletarServico(Long id) {
        Optional<Servico> servico = servicoRepositorio.findById(id);
        if (servico.isPresent()) {
            servicoRepositorio.delete(servico.get());
            return true;
        }
        return false;
    }

    public List<Servico> buscarServicosPorUsuario(Long usuarioId) {
        return servicoRepositorio.findByUsuarioId(usuarioId);
    }

    public List<Servico> buscarServicosPorVeiculo(Long veiculoId) {
        return servicoRepositorio.findByVeiculoId(veiculoId);
    }

    public List<Servico> buscarServicosPorCategoria(String categoria) {
        return servicoRepositorio.findByCategoria(categoria);
    }

    public List<Servico> buscarServicosPorUsuarioECategoria(Long usuarioId, String categoria) {
        return servicoRepositorio.findByUsuarioIdAndCategoria(usuarioId, categoria);
    }
}