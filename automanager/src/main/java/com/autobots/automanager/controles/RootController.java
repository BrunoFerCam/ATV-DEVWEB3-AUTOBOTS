package com.autobots.automanager.controles;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import org.springframework.hateoas.RepresentationModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.Data;
import lombok.EqualsAndHashCode;

@RestController
@RequestMapping("/")
public class RootController {

    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class RootResource extends RepresentationModel<RootResource> {
        private String message = "AutoManager API - Sistema de Gestão de Clientes para Oficinas";
        private String version = "1.0.0";
        private String description = "API REST implementada seguindo o Richardson Maturity Model (RMM) Nível 3";
    }

    // GET / - Endpoint raiz com HATEOAS (RMM Nível 3)
    @GetMapping
    public ResponseEntity<RootResource> getRoot() {
        RootResource root = new RootResource();
        
        // Links HATEOAS para navegação
        root.add(linkTo(methodOn(RootController.class).getRoot()).withSelfRel());
        root.add(linkTo(methodOn(ClienteControle.class).listarTodosClientes()).withRel("clientes"));
        root.add(linkTo(methodOn(EmpresaControle.class).listarTodasEmpresas()).withRel("empresas"));
        root.add(linkTo(methodOn(UsuarioControle.class).listarTodosUsuarios()).withRel("usuarios"));
        root.add(linkTo(methodOn(VeiculoControle.class).listarTodosVeiculos()).withRel("veiculos"));
        root.add(linkTo(methodOn(MercadoriaControle.class).listarTodasMercadorias()).withRel("mercadorias"));
        root.add(linkTo(methodOn(ServicoController.class).listarTodosServicos()).withRel("servicos"));
        root.add(linkTo(methodOn(DocumentoController.class).listarTodosDocumentos()).withRel("documentos"));
        root.add(linkTo(methodOn(EnderecoController.class).listarTodosEnderecos()).withRel("enderecos"));
        root.add(linkTo(methodOn(TelefoneController.class).listarTodosTelefones()).withRel("telefones"));
        
        return ResponseEntity.ok(root);
    }
} 