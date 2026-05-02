package com.autobots.automanager.servicos;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autobots.automanager.entidades.Empresa;
import com.autobots.automanager.repositorios.EmpresaRepositorio;

@Service
public class EmpresaServico {

    @Autowired
    private EmpresaRepositorio empresaRepositorio;

    public List<Empresa> listarTodasEmpresas() {
        return empresaRepositorio.findAll();
    }

    public Optional<Empresa> buscarEmpresaPorId(Long id) {
        return empresaRepositorio.findById(id);
    }

    public Empresa criarEmpresa(Empresa empresa) {
        empresa.setDataCadastro(new Date());
        empresa.setAtivo(true);
        return empresaRepositorio.save(empresa);
    }

    public Empresa atualizarEmpresa(Long id, Empresa empresa) {
        Optional<Empresa> empresaExistente = empresaRepositorio.findById(id);
        if (empresaExistente.isPresent()) {
            Empresa empresaAtualizada = empresaExistente.get();
            empresaAtualizada.setRazaoSocial(empresa.getRazaoSocial());
            empresaAtualizada.setCnpj(empresa.getCnpj());
            empresaAtualizada.setNomeFantasia(empresa.getNomeFantasia());
            empresaAtualizada.setInscricaoEstadual(empresa.getInscricaoEstadual());
            empresaAtualizada.setInscricaoMunicipal(empresa.getInscricaoMunicipal());
            empresaAtualizada.setTelefone(empresa.getTelefone());
            empresaAtualizada.setEmail(empresa.getEmail());
            empresaAtualizada.setSite(empresa.getSite());
            empresaAtualizada.setDataAtualizacao(new Date());
            empresaAtualizada.setAtivo(empresa.isAtivo());
            return empresaRepositorio.save(empresaAtualizada);
        }
        return null;
    }

    public boolean deletarEmpresa(Long id) {
        Optional<Empresa> empresa = empresaRepositorio.findById(id);
        if (empresa.isPresent()) {
            empresaRepositorio.delete(empresa.get());
            return true;
        }
        return false;
    }

    public Optional<Empresa> buscarEmpresaPorCnpj(String cnpj) {
        return Optional.ofNullable(empresaRepositorio.findByCnpj(cnpj));
    }

    public boolean existeEmpresaPorCnpj(String cnpj) {
        return empresaRepositorio.existsByCnpj(cnpj);
    }
} 