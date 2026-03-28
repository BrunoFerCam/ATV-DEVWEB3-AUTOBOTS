package com.autobots.automanager.servicos;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autobots.automanager.entidades.Documento;
import com.autobots.automanager.repositorios.DocumentoRepositorio;

@Service
public class DocumentoServico {

    @Autowired
    private DocumentoRepositorio documentoRepositorio;

    // Create - Criar novo documento
    public Documento criarDocumento(Documento documento) {
        return documentoRepositorio.save(documento);
    }

    // Read - Buscar todos os documentos
    public List<Documento> listarTodosDocumentos() {
        return documentoRepositorio.findAll();
    }

    // Read - Buscar documento por ID
    public Optional<Documento> buscarDocumentoPorId(Long id) {
        return documentoRepositorio.findById(id);
    }

    // Update - Atualizar documento
    public Documento atualizarDocumento(Long id, Documento documentoAtualizado) {
        Optional<Documento> documentoExistente = documentoRepositorio.findById(id);
        if (documentoExistente.isPresent()) {
            return documentoRepositorio.save(documentoAtualizado);
        }
        return null;
    }

    // Delete - Deletar documento
    public boolean deletarDocumento(Long id) {
        if (documentoRepositorio.existsById(id)) {
            documentoRepositorio.deleteById(id);
            return true;
        }
        return false;
    }
} 