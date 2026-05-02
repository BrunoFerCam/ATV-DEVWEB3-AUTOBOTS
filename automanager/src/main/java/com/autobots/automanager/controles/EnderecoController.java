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

import com.autobots.automanager.dto.EnderecoDTO;
import com.autobots.automanager.entidades.Endereco;
import com.autobots.automanager.servicos.EnderecoServico;
import com.autobots.automanager.servicos.HateoasService;

@RestController
@RequestMapping("/enderecos")
public class EnderecoController {

    @Autowired
    private EnderecoServico enderecoServico;
    
    @Autowired
    private HateoasService hateoasService;

    // GET /enderecos - Listar todos os endereços (RMM Nível 3 - HATEOAS)
    @GetMapping
    public ResponseEntity<CollectionModel<EnderecoDTO>> listarTodosEnderecos() {
        List<Endereco> enderecos = enderecoServico.listarTodosEnderecos();
        List<EnderecoDTO> enderecosDTO = hateoasService.adicionarLinksListaEnderecos(enderecos);
        
        CollectionModel<EnderecoDTO> collectionModel = CollectionModel.of(enderecosDTO);
        collectionModel.add(linkTo(methodOn(EnderecoController.class).listarTodosEnderecos()).withSelfRel());
        
        return ResponseEntity.ok(collectionModel);
    }

    // GET /enderecos/{id} - Buscar endereço por ID (RMM Nível 3 - HATEOAS)
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<EnderecoDTO>> buscarEnderecoPorId(@PathVariable Long id) {
        Optional<Endereco> endereco = enderecoServico.buscarEnderecoPorId(id);
        if (endereco.isPresent()) {
            EnderecoDTO enderecoDTO = hateoasService.adicionarLinksEndereco(endereco.get());
            EntityModel<EnderecoDTO> entityModel = EntityModel.of(enderecoDTO);
            return ResponseEntity.ok(entityModel);
        }
        return ResponseEntity.notFound().build();
    }

    // POST /enderecos - Criar novo endereço (RMM Nível 2 - Métodos HTTP corretos)
    @PostMapping
    public ResponseEntity<EntityModel<EnderecoDTO>> criarEndereco(@RequestBody Endereco endereco) {
        Endereco enderecoCriado = enderecoServico.criarEndereco(endereco);
        EnderecoDTO enderecoDTO = hateoasService.adicionarLinksEndereco(enderecoCriado);
        EntityModel<EnderecoDTO> entityModel = EntityModel.of(enderecoDTO);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(entityModel);
    }

    // PUT /enderecos/{id} - Atualizar endereço (RMM Nível 2 - Métodos HTTP corretos)
    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<EnderecoDTO>> atualizarEndereco(@PathVariable Long id, @RequestBody Endereco endereco) {
        Endereco enderecoAtualizado = enderecoServico.atualizarEndereco(id, endereco);
        if (enderecoAtualizado != null) {
            EnderecoDTO enderecoDTO = hateoasService.adicionarLinksEndereco(enderecoAtualizado);
            EntityModel<EnderecoDTO> entityModel = EntityModel.of(enderecoDTO);
            return ResponseEntity.ok(entityModel);
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE /enderecos/{id} - Deletar endereço (RMM Nível 2 - Métodos HTTP corretos)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarEndereco(@PathVariable Long id) {
        boolean deletado = enderecoServico.deletarEndereco(id);
        if (deletado) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
} 