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

import com.autobots.automanager.entidades.Telefone;
import com.autobots.automanager.servicos.TelefoneServico;

@RestController
@RequestMapping("/telefones")
public class TelefoneController {

    @Autowired
    private TelefoneServico telefoneServico;

    // GET /telefones - Listar todos os telefones
    @GetMapping
    public ResponseEntity<List<Telefone>> listarTodosTelefones() {
        List<Telefone> telefones = telefoneServico.listarTodosTelefones();
        return ResponseEntity.ok(telefones);
    }

    // GET /telefones/{id} - Buscar telefone por ID
    @GetMapping("/{id}")
    public ResponseEntity<Telefone> buscarTelefonePorId(@PathVariable Long id) {
        Optional<Telefone> telefone = telefoneServico.buscarTelefonePorId(id);
        return telefone.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    // POST /telefones - Criar novo telefone
    @PostMapping
    public ResponseEntity<Telefone> criarTelefone(@RequestBody Telefone telefone) {
        Telefone telefoneCriado = telefoneServico.criarTelefone(telefone);
        return ResponseEntity.status(HttpStatus.CREATED).body(telefoneCriado);
    }

    // PUT /telefones/{id} - Atualizar telefone
    @PutMapping("/{id}")
    public ResponseEntity<Telefone> atualizarTelefone(@PathVariable Long id, @RequestBody Telefone telefone) {
        Telefone telefoneAtualizado = telefoneServico.atualizarTelefone(id, telefone);
        if (telefoneAtualizado != null) {
            return ResponseEntity.ok(telefoneAtualizado);
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE /telefones/{id} - Deletar telefone
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTelefone(@PathVariable Long id) {
        boolean deletado = telefoneServico.deletarTelefone(id);
        if (deletado) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
} 