package com.autobots.automanager.servicos;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autobots.automanager.entidades.Veiculo;
import com.autobots.automanager.repositorios.VeiculoRepositorio;

@Service
public class VeiculoServico {

    @Autowired
    private VeiculoRepositorio veiculoRepositorio;

    public List<Veiculo> listarTodosVeiculos() {
        return veiculoRepositorio.findAll();
    }

    public Optional<Veiculo> buscarVeiculoPorId(Long id) {
        return veiculoRepositorio.findById(id);
    }

    public Veiculo criarVeiculo(Veiculo veiculo) {
        veiculo.setDataCadastro(new Date());
        veiculo.setAtivo(true);
        return veiculoRepositorio.save(veiculo);
    }

    public Veiculo atualizarVeiculo(Long id, Veiculo veiculo) {
        Optional<Veiculo> veiculoExistente = veiculoRepositorio.findById(id);
        if (veiculoExistente.isPresent()) {
            Veiculo veiculoAtualizado = veiculoExistente.get();
            veiculoAtualizado.setPlaca(veiculo.getPlaca());
            veiculoAtualizado.setMarca(veiculo.getMarca());
            veiculoAtualizado.setModelo(veiculo.getModelo());
            veiculoAtualizado.setCor(veiculo.getCor());
            veiculoAtualizado.setAnoFabricacao(veiculo.getAnoFabricacao());
            veiculoAtualizado.setAnoModelo(veiculo.getAnoModelo());
            veiculoAtualizado.setChassi(veiculo.getChassi());
            veiculoAtualizado.setRenavam(veiculo.getRenavam());
            veiculoAtualizado.setCombustivel(veiculo.getCombustivel());
            veiculoAtualizado.setCategoria(veiculo.getCategoria());
            veiculoAtualizado.setProprietario(veiculo.getProprietario());
            veiculoAtualizado.setDataAtualizacao(new Date());
            veiculoAtualizado.setAtivo(veiculo.isAtivo());
            return veiculoRepositorio.save(veiculoAtualizado);
        }
        return null;
    }

    public boolean deletarVeiculo(Long id) {
        Optional<Veiculo> veiculo = veiculoRepositorio.findById(id);
        if (veiculo.isPresent()) {
            veiculoRepositorio.delete(veiculo.get());
            return true;
        }
        return false;
    }

    public Optional<Veiculo> buscarVeiculoPorPlaca(String placa) {
        return veiculoRepositorio.findByPlaca(placa);
    }

    public List<Veiculo> buscarVeiculosPorProprietario(Long proprietarioId) {
        return veiculoRepositorio.findByProprietarioId(proprietarioId);
    }

    public List<Veiculo> buscarVeiculosPorMarcaEModelo(String marca, String modelo) {
        return veiculoRepositorio.findByMarcaAndModelo(marca, modelo);
    }

    public boolean existeVeiculoPorPlaca(String placa) {
        return veiculoRepositorio.existsByPlaca(placa);
    }
} 