package com.autobots.automanager.controles;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.autobots.automanager.entidades.Documento;
import com.autobots.automanager.servicos.DocumentoServico;

@RestController
@RequestMapping("/documentos")
public class DocumentoController {

    @Autowired
    private DocumentoServico documentoServico;

    // GET /documentos - Listar todos os documentos
    @GetMapping
    public ResponseEntity<List<Documento>> listarTodosDocumentos() {
        List<Documento> documentos = documentoServico.listarTodosDocumentos();
        return ResponseEntity.ok(documentos);
    }

    // GET /documentos/{id} - Buscar documento por ID
    @GetMapping("/{id}")
    public ResponseEntity<Documento> buscarDocumentoPorId(@PathVariable Long id) {
        Optional<Documento> documento = documentoServico.buscarDocumentoPorId(id);
        return documento.map(ResponseEntity::ok)
                       .orElse(ResponseEntity.notFound().build());
    }

    // POST /documentos - Criar novo documento
    @PostMapping
    public ResponseEntity<Documento> criarDocumento(@RequestBody Documento documento) {
        Documento documentoCriado = documentoServico.criarDocumento(documento);
        return ResponseEntity.status(HttpStatus.CREATED).body(documentoCriado);
    }

    // PUT /documentos/{id} - Atualizar documento
    @PutMapping("/{id}")
    public ResponseEntity<Documento> atualizarDocumento(@PathVariable Long id, @RequestBody Documento documento) {
        Documento documentoAtualizado = documentoServico.atualizarDocumento(id, documento);
        if (documentoAtualizado != null) {
            return ResponseEntity.ok(documentoAtualizado);
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE /documentos/{id} - Deletar documento
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarDocumento(@PathVariable Long id) {
        boolean deletado = documentoServico.deletarDocumento(id);
        if (deletado) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
