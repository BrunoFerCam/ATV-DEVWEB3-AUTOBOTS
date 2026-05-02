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

import com.autobots.automanager.dto.VeiculoDTO;
import com.autobots.automanager.entidades.Veiculo;
import com.autobots.automanager.servicos.HateoasService;
import com.autobots.automanager.servicos.VeiculoServico;

@RestController
@RequestMapping("/veiculos")
public class VeiculoControle {

    @Autowired
    private VeiculoServico veiculoServico;

    @Autowired
    private HateoasService hateoasService;

    @GetMapping
    public ResponseEntity<CollectionModel<VeiculoDTO>> listarTodosVeiculos() {
        List<Veiculo> veiculos = veiculoServico.listarTodosVeiculos();
        List<VeiculoDTO> veiculosDTO = hateoasService.adicionarLinksListaVeiculos(veiculos);
        CollectionModel<VeiculoDTO> collectionModel = CollectionModel.of(veiculosDTO);
        collectionModel.add(linkTo(methodOn(VeiculoControle.class).listarTodosVeiculos()).withSelfRel());
        return ResponseEntity.ok(collectionModel);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<VeiculoDTO>> buscarVeiculoPorId(@PathVariable Long id) {
        Optional<Veiculo> veiculo = veiculoServico.buscarVeiculoPorId(id);
        if (veiculo.isPresent()) {
            VeiculoDTO veiculoDTO = hateoasService.adicionarLinksVeiculo(veiculo.get());
            return ResponseEntity.ok(EntityModel.of(veiculoDTO));
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<EntityModel<VeiculoDTO>> criarVeiculo(@RequestBody Veiculo veiculo) {
        Veiculo veiculoCriado = veiculoServico.criarVeiculo(veiculo);
        VeiculoDTO veiculoDTO = hateoasService.adicionarLinksVeiculo(veiculoCriado);
        return ResponseEntity.status(HttpStatus.CREATED).body(EntityModel.of(veiculoDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<VeiculoDTO>> atualizarVeiculo(@PathVariable Long id, @RequestBody Veiculo veiculo) {
        Veiculo veiculoAtualizado = veiculoServico.atualizarVeiculo(id, veiculo);
        if (veiculoAtualizado != null) {
            VeiculoDTO veiculoDTO = hateoasService.adicionarLinksVeiculo(veiculoAtualizado);
            return ResponseEntity.ok(EntityModel.of(veiculoDTO));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarVeiculo(@PathVariable Long id) {
        if (veiculoServico.deletarVeiculo(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}