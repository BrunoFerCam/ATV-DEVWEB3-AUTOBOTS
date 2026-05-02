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

import com.autobots.automanager.dto.ServicoDTO;
import com.autobots.automanager.entidades.Servico;
import com.autobots.automanager.servicos.HateoasService;
import com.autobots.automanager.servicos.ServicoServico;

@RestController
@RequestMapping("/servicos")
public class ServicoController {

    @Autowired
    private ServicoServico servicoServico;

    @Autowired
    private HateoasService hateoasService;

    @GetMapping
    public ResponseEntity<CollectionModel<ServicoDTO>> listarTodosServicos() {
        List<Servico> servicos = servicoServico.listarTodosServicos();
        List<ServicoDTO> servicosDTO = hateoasService.adicionarLinksListaServicos(servicos);
        CollectionModel<ServicoDTO> collectionModel = CollectionModel.of(servicosDTO);
        collectionModel.add(linkTo(methodOn(ServicoController.class).listarTodosServicos()).withSelfRel());
        return ResponseEntity.ok(collectionModel);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<ServicoDTO>> buscarServicoPorId(@PathVariable Long id) {
        Optional<Servico> servico = servicoServico.buscarServicoPorId(id);
        if (servico.isPresent()) {
            ServicoDTO servicoDTO = hateoasService.adicionarLinksServico(servico.get());
            return ResponseEntity.ok(EntityModel.of(servicoDTO));
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<EntityModel<ServicoDTO>> criarServico(@RequestBody Servico servico) {
        Servico servicoCriado = servicoServico.criarServico(servico);
        ServicoDTO servicoDTO = hateoasService.adicionarLinksServico(servicoCriado);
        return ResponseEntity.status(HttpStatus.CREATED).body(EntityModel.of(servicoDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<ServicoDTO>> atualizarServico(@PathVariable Long id, @RequestBody Servico servico) {
        Servico servicoAtualizado = servicoServico.atualizarServico(id, servico);
        if (servicoAtualizado != null) {
            ServicoDTO servicoDTO = hateoasService.adicionarLinksServico(servicoAtualizado);
            return ResponseEntity.ok(EntityModel.of(servicoDTO));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarServico(@PathVariable Long id) {
        if (servicoServico.deletarServico(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}