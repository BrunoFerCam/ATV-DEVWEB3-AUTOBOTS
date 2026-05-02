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

import com.autobots.automanager.dto.TelefoneDTO;
import com.autobots.automanager.entidades.Telefone;
import com.autobots.automanager.servicos.TelefoneServico;
import com.autobots.automanager.servicos.HateoasService;

@RestController
@RequestMapping("/telefones")
public class TelefoneController {

    @Autowired
    private TelefoneServico telefoneServico;
    
    @Autowired
    private HateoasService hateoasService;

    // GET /telefones - Listar todos os telefones (RMM Nível 3 - HATEOAS)
    @GetMapping
    public ResponseEntity<CollectionModel<TelefoneDTO>> listarTodosTelefones() {
        List<Telefone> telefones = telefoneServico.listarTodosTelefones();
        List<TelefoneDTO> telefonesDTO = hateoasService.adicionarLinksListaTelefones(telefones);
        
        CollectionModel<TelefoneDTO> collectionModel = CollectionModel.of(telefonesDTO);
        collectionModel.add(linkTo(methodOn(TelefoneController.class).listarTodosTelefones()).withSelfRel());
        
        return ResponseEntity.ok(collectionModel);
    }

    // GET /telefones/{id} - Buscar telefone por ID (RMM Nível 3 - HATEOAS)
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<TelefoneDTO>> buscarTelefonePorId(@PathVariable Long id) {
        Optional<Telefone> telefone = telefoneServico.buscarTelefonePorId(id);
        if (telefone.isPresent()) {
            TelefoneDTO telefoneDTO = hateoasService.adicionarLinksTelefone(telefone.get());
            EntityModel<TelefoneDTO> entityModel = EntityModel.of(telefoneDTO);
            return ResponseEntity.ok(entityModel);
        }
        return ResponseEntity.notFound().build();
    }

    // POST /telefones - Criar novo telefone (RMM Nível 2 - Métodos HTTP corretos)
    @PostMapping
    public ResponseEntity<EntityModel<TelefoneDTO>> criarTelefone(@RequestBody Telefone telefone) {
        Telefone telefoneCriado = telefoneServico.criarTelefone(telefone);
        TelefoneDTO telefoneDTO = hateoasService.adicionarLinksTelefone(telefoneCriado);
        EntityModel<TelefoneDTO> entityModel = EntityModel.of(telefoneDTO);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(entityModel);
    }

    // PUT /telefones/{id} - Atualizar telefone (RMM Nível 2 - Métodos HTTP corretos)
    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<TelefoneDTO>> atualizarTelefone(@PathVariable Long id, @RequestBody Telefone telefone) {
        Telefone telefoneAtualizado = telefoneServico.atualizarTelefone(id, telefone);
        if (telefoneAtualizado != null) {
            TelefoneDTO telefoneDTO = hateoasService.adicionarLinksTelefone(telefoneAtualizado);
            EntityModel<TelefoneDTO> entityModel = EntityModel.of(telefoneDTO);
            return ResponseEntity.ok(entityModel);
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE /telefones/{id} - Deletar telefone (RMM Nível 2 - Métodos HTTP corretos)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTelefone(@PathVariable Long id) {
        boolean deletado = telefoneServico.deletarTelefone(id);
        if (deletado) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
} 