package com.autobots.automanager.servicos;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autobots.automanager.entidades.Mercadoria;
import com.autobots.automanager.repositorios.MercadoriaRepositorio;

@Service
public class MercadoriaServico {

    @Autowired
    private MercadoriaRepositorio mercadoriaRepositorio;

    public List<Mercadoria> listarTodasMercadorias() {
        return mercadoriaRepositorio.findAll();
    }

    public Optional<Mercadoria> buscarMercadoriaPorId(Long id) {
        return mercadoriaRepositorio.findById(id);
    }

    public Mercadoria criarMercadoria(Mercadoria mercadoria) {
        mercadoria.setDataCadastro(new Date());
        mercadoria.setAtivo(true);
        return mercadoriaRepositorio.save(mercadoria);
    }

    public Mercadoria atualizarMercadoria(Long id, Mercadoria mercadoria) {
        Optional<Mercadoria> mercadoriaExistente = mercadoriaRepositorio.findById(id);
        if (mercadoriaExistente.isPresent()) {
            Mercadoria mercadoriaAtualizada = mercadoriaExistente.get();
            mercadoriaAtualizada.setNome(mercadoria.getNome());
            mercadoriaAtualizada.setDescricao(mercadoria.getDescricao());
            mercadoriaAtualizada.setCodigo(mercadoria.getCodigo());
            mercadoriaAtualizada.setCategoria(mercadoria.getCategoria());
            mercadoriaAtualizada.setMarca(mercadoria.getMarca());
            mercadoriaAtualizada.setModelo(mercadoria.getModelo());
            mercadoriaAtualizada.setPreco(mercadoria.getPreco());
            mercadoriaAtualizada.setQuantidade(mercadoria.getQuantidade());
            mercadoriaAtualizada.setUnidadeMedida(mercadoria.getUnidadeMedida());
            mercadoriaAtualizada.setUsuario(mercadoria.getUsuario());
            mercadoriaAtualizada.setVeiculo(mercadoria.getVeiculo());
            mercadoriaAtualizada.setDataAtualizacao(new Date());
            mercadoriaAtualizada.setAtivo(mercadoria.isAtivo());
            return mercadoriaRepositorio.save(mercadoriaAtualizada);
        }
        return null;
    }

    public boolean deletarMercadoria(Long id) {
        Optional<Mercadoria> mercadoria = mercadoriaRepositorio.findById(id);
        if (mercadoria.isPresent()) {
            mercadoriaRepositorio.delete(mercadoria.get());
            return true;
        }
        return false;
    }

    public List<Mercadoria> buscarMercadoriasPorUsuario(Long usuarioId) {
        return mercadoriaRepositorio.findByUsuarioId(usuarioId);
    }

    public List<Mercadoria> buscarMercadoriasPorVeiculo(Long veiculoId) {
        return mercadoriaRepositorio.findByVeiculoId(veiculoId);
    }

    public List<Mercadoria> buscarMercadoriasPorCategoria(String categoria) {
        return mercadoriaRepositorio.findByCategoria(categoria);
    }

    public List<Mercadoria> buscarMercadoriasPorUsuarioECategoria(Long usuarioId, String categoria) {
        return mercadoriaRepositorio.findByUsuarioIdAndCategoria(usuarioId, categoria);
    }
} 