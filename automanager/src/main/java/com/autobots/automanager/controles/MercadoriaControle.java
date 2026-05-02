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

import com.autobots.automanager.dto.MercadoriaDTO;
import com.autobots.automanager.entidades.Mercadoria;
import com.autobots.automanager.servicos.HateoasService;
import com.autobots.automanager.servicos.MercadoriaServico;

@RestController
@RequestMapping("/mercadorias")
public class MercadoriaControle {

    @Autowired
    private MercadoriaServico mercadoriaServico;

    @Autowired
    private HateoasService hateoasService;

    @GetMapping
    public ResponseEntity<CollectionModel<MercadoriaDTO>> listarTodasMercadorias() {
        List<Mercadoria> mercadorias = mercadoriaServico.listarTodasMercadorias();
        List<MercadoriaDTO> mercadoriasDTO = hateoasService.adicionarLinksListaMercadorias(mercadorias);
        CollectionModel<MercadoriaDTO> collectionModel = CollectionModel.of(mercadoriasDTO);
        collectionModel.add(linkTo(methodOn(MercadoriaControle.class).listarTodasMercadorias()).withSelfRel());
        return ResponseEntity.ok(collectionModel);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<MercadoriaDTO>> buscarMercadoriaPorId(@PathVariable Long id) {
        Optional<Mercadoria> mercadoria = mercadoriaServico.buscarMercadoriaPorId(id);
        if (mercadoria.isPresent()) {
            MercadoriaDTO mercadoriaDTO = hateoasService.adicionarLinksMercadoria(mercadoria.get());
            return ResponseEntity.ok(EntityModel.of(mercadoriaDTO));
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<EntityModel<MercadoriaDTO>> criarMercadoria(@RequestBody Mercadoria mercadoria) {
        Mercadoria mercadoriaCriada = mercadoriaServico.criarMercadoria(mercadoria);
        MercadoriaDTO mercadoriaDTO = hateoasService.adicionarLinksMercadoria(mercadoriaCriada);
        return ResponseEntity.status(HttpStatus.CREATED).body(EntityModel.of(mercadoriaDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<MercadoriaDTO>> atualizarMercadoria(@PathVariable Long id, @RequestBody Mercadoria mercadoria) {
        Mercadoria mercadoriaAtualizada = mercadoriaServico.atualizarMercadoria(id, mercadoria);
        if (mercadoriaAtualizada != null) {
            MercadoriaDTO mercadoriaDTO = hateoasService.adicionarLinksMercadoria(mercadoriaAtualizada);
            return ResponseEntity.ok(EntityModel.of(mercadoriaDTO));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarMercadoria(@PathVariable Long id) {
        if (mercadoriaServico.deletarMercadoria(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}