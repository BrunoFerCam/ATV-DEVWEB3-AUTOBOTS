package com.autobots.automanager.controles;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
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

import com.autobots.automanager.dto.DocumentoDTO;
import com.autobots.automanager.entidades.Documento;
import com.autobots.automanager.servicos.DocumentoServico;
import com.autobots.automanager.servicos.HateoasService;

@RestController
@RequestMapping("/documentos")
public class DocumentoController {

    @Autowired
    private DocumentoServico documentoServico;
    
    @Autowired
    private HateoasService hateoasService;

    // GET /documentos - Listar todos os documentos (RMM Nível 3 - HATEOAS)
    @GetMapping
    public ResponseEntity<CollectionModel<DocumentoDTO>> listarTodosDocumentos() {
        List<Documento> documentos = documentoServico.listarTodosDocumentos();
        List<DocumentoDTO> documentosDTO = hateoasService.adicionarLinksListaDocumentos(documentos);
        
        CollectionModel<DocumentoDTO> collectionModel = CollectionModel.of(documentosDTO);
        collectionModel.add(linkTo(methodOn(DocumentoController.class).listarTodosDocumentos()).withSelfRel());
        
        return ResponseEntity.ok(collectionModel);
    }

    // GET /documentos/{id} - Buscar documento por ID (RMM Nível 3 - HATEOAS)
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<DocumentoDTO>> buscarDocumentoPorId(@PathVariable Long id) {
        Optional<Documento> documento = documentoServico.buscarDocumentoPorId(id);
        if (documento.isPresent()) {
            DocumentoDTO documentoDTO = hateoasService.adicionarLinksDocumento(documento.get());
            EntityModel<DocumentoDTO> entityModel = EntityModel.of(documentoDTO);
            return ResponseEntity.ok(entityModel);
        }
        return ResponseEntity.notFound().build();
    }

    // POST /documentos - Criar novo documento (RMM Nível 2 - Métodos HTTP corretos)
    @PostMapping
    public ResponseEntity<EntityModel<DocumentoDTO>> criarDocumento(@RequestBody Documento documento) {
        Documento documentoCriado = documentoServico.criarDocumento(documento);
        DocumentoDTO documentoDTO = hateoasService.adicionarLinksDocumento(documentoCriado);
        EntityModel<DocumentoDTO> entityModel = EntityModel.of(documentoDTO);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(entityModel);
    }

    // PUT /documentos/{id} - Atualizar documento (RMM Nível 2 - Métodos HTTP corretos)
    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<DocumentoDTO>> atualizarDocumento(@PathVariable Long id, @RequestBody Documento documento) {
        Documento documentoAtualizado = documentoServico.atualizarDocumento(id, documento);
        if (documentoAtualizado != null) {
            DocumentoDTO documentoDTO = hateoasService.adicionarLinksDocumento(documentoAtualizado);
            EntityModel<DocumentoDTO> entityModel = EntityModel.of(documentoDTO);
            return ResponseEntity.ok(entityModel);
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE /documentos/{id} - Deletar documento (RMM Nível 2 - Métodos HTTP corretos)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarDocumento(@PathVariable Long id) {
        boolean deletado = documentoServico.deletarDocumento(id);
        if (deletado) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
