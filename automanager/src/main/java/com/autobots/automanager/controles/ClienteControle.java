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

import com.autobots.automanager.entidades.Cliente;
import com.autobots.automanager.servicos.ClienteServico;

@RestController
@RequestMapping("/clientes")
public class ClienteControle {

	@Autowired
	private ClienteServico clienteServico;

	// GET /clientes - Listar todos os clientes
	@GetMapping
	public ResponseEntity<List<Cliente>> listarTodosClientes() {
		List<Cliente> clientes = clienteServico.listarTodosClientes();
		return ResponseEntity.ok(clientes);
	}

	// GET /clientes/{id} - Buscar cliente por ID
	@GetMapping("/{id}")
	public ResponseEntity<Cliente> buscarClientePorId(@PathVariable Long id) {
		Optional<Cliente> cliente = clienteServico.buscarClientePorId(id);
		return cliente.map(ResponseEntity::ok)
					 .orElse(ResponseEntity.notFound().build());
	}

	// POST /clientes - Criar novo cliente
	@PostMapping
	public ResponseEntity<Cliente> criarCliente(@RequestBody Cliente cliente) {
		Cliente clienteCriado = clienteServico.criarCliente(cliente);
		return ResponseEntity.status(HttpStatus.CREATED).body(clienteCriado);
	}

	// PUT /clientes/{id} - Atualizar cliente
	@PutMapping("/{id}")
	public ResponseEntity<Cliente> atualizarCliente(@PathVariable Long id, @RequestBody Cliente cliente) {
		Cliente clienteAtualizado = clienteServico.atualizarCliente(id, cliente);
		if (clienteAtualizado != null) {
			return ResponseEntity.ok(clienteAtualizado);
		}
		return ResponseEntity.notFound().build();
	}

	// DELETE /clientes/{id} - Deletar cliente
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletarCliente(@PathVariable Long id) {
		boolean deletado = clienteServico.deletarCliente(id);
		if (deletado) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}
}
