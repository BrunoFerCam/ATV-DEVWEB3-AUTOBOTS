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

import com.autobots.automanager.dto.UsuarioDTO;
import com.autobots.automanager.entidades.Usuario;
import com.autobots.automanager.servicos.HateoasService;
import com.autobots.automanager.servicos.UsuarioServico;

@RestController
@RequestMapping("/usuarios")
public class UsuarioControle {

    @Autowired
    private UsuarioServico usuarioServico;

    @Autowired
    private HateoasService hateoasService;

    @GetMapping
    public ResponseEntity<CollectionModel<UsuarioDTO>> listarTodosUsuarios() {
        List<Usuario> usuarios = usuarioServico.listarTodosUsuarios();
        List<UsuarioDTO> usuariosDTO = hateoasService.adicionarLinksListaUsuarios(usuarios);
        CollectionModel<UsuarioDTO> collectionModel = CollectionModel.of(usuariosDTO);
        collectionModel.add(linkTo(methodOn(UsuarioControle.class).listarTodosUsuarios()).withSelfRel());
        return ResponseEntity.ok(collectionModel);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<UsuarioDTO>> buscarUsuarioPorId(@PathVariable Long id) {
        Optional<Usuario> usuario = usuarioServico.buscarUsuarioPorId(id);
        if (usuario.isPresent()) {
            UsuarioDTO usuarioDTO = hateoasService.adicionarLinksUsuario(usuario.get());
            return ResponseEntity.ok(EntityModel.of(usuarioDTO));
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<EntityModel<UsuarioDTO>> criarUsuario(@RequestBody Usuario usuario) {
        Usuario usuarioCriado = usuarioServico.criarUsuario(usuario);
        UsuarioDTO usuarioDTO = hateoasService.adicionarLinksUsuario(usuarioCriado);
        return ResponseEntity.status(HttpStatus.CREATED).body(EntityModel.of(usuarioDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<UsuarioDTO>> atualizarUsuario(@PathVariable Long id, @RequestBody Usuario usuario) {
        Usuario usuarioAtualizado = usuarioServico.atualizarUsuario(id, usuario);
        if (usuarioAtualizado != null) {
            UsuarioDTO usuarioDTO = hateoasService.adicionarLinksUsuario(usuarioAtualizado);
            return ResponseEntity.ok(EntityModel.of(usuarioDTO));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuario(@PathVariable Long id) {
        if (usuarioServico.deletarUsuario(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}