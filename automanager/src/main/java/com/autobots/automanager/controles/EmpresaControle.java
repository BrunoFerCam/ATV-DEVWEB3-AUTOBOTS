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

import com.autobots.automanager.dto.EmpresaDTO;
import com.autobots.automanager.entidades.Empresa;
import com.autobots.automanager.servicos.EmpresaServico;
import com.autobots.automanager.servicos.HateoasService;

@RestController
@RequestMapping("/empresas")
public class EmpresaControle {

    @Autowired
    private EmpresaServico empresaServico;

    @Autowired
    private HateoasService hateoasService;

    @GetMapping
    public ResponseEntity<CollectionModel<EmpresaDTO>> listarTodasEmpresas() {
        List<Empresa> empresas = empresaServico.listarTodasEmpresas();
        List<EmpresaDTO> empresasDTO = hateoasService.adicionarLinksListaEmpresas(empresas);
        CollectionModel<EmpresaDTO> collectionModel = CollectionModel.of(empresasDTO);
        collectionModel.add(linkTo(methodOn(EmpresaControle.class).listarTodasEmpresas()).withSelfRel());
        return ResponseEntity.ok(collectionModel);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<EmpresaDTO>> buscarEmpresaPorId(@PathVariable Long id) {
        Optional<Empresa> empresa = empresaServico.buscarEmpresaPorId(id);
        if (empresa.isPresent()) {
            EmpresaDTO empresaDTO = hateoasService.adicionarLinksEmpresa(empresa.get());
            return ResponseEntity.ok(EntityModel.of(empresaDTO));
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<EntityModel<EmpresaDTO>> criarEmpresa(@RequestBody Empresa empresa) {
        Empresa empresaCriada = empresaServico.criarEmpresa(empresa);
        EmpresaDTO empresaDTO = hateoasService.adicionarLinksEmpresa(empresaCriada);
        return ResponseEntity.status(HttpStatus.CREATED).body(EntityModel.of(empresaDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<EmpresaDTO>> atualizarEmpresa(@PathVariable Long id, @RequestBody Empresa empresa) {
        Empresa empresaAtualizada = empresaServico.atualizarEmpresa(id, empresa);
        if (empresaAtualizada != null) {
            EmpresaDTO empresaDTO = hateoasService.adicionarLinksEmpresa(empresaAtualizada);
            return ResponseEntity.ok(EntityModel.of(empresaDTO));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarEmpresa(@PathVariable Long id) {
        if (empresaServico.deletarEmpresa(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}