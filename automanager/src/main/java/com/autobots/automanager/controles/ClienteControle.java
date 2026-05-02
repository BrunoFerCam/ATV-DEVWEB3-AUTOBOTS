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

import com.autobots.automanager.dto.ClienteDTO;
import com.autobots.automanager.entidades.Cliente;
import com.autobots.automanager.servicos.ClienteServico;
import com.autobots.automanager.servicos.HateoasService;

@RestController
@RequestMapping("/clientes")
public class ClienteControle {

	@Autowired
	private ClienteServico clienteServico;
	
	@Autowired
	private HateoasService hateoasService;

	// GET /clientes - Listar todos os clientes (RMM Nível 3 - HATEOAS)
	@GetMapping
	public ResponseEntity<CollectionModel<ClienteDTO>> listarTodosClientes() {
		List<Cliente> clientes = clienteServico.listarTodosClientes();
		List<ClienteDTO> clientesDTO = hateoasService.adicionarLinksListaClientes(clientes);
		
		CollectionModel<ClienteDTO> collectionModel = CollectionModel.of(clientesDTO);
		collectionModel.add(linkTo(methodOn(ClienteControle.class).listarTodosClientes()).withSelfRel());
		
		return ResponseEntity.ok(collectionModel);
	}

	// GET /clientes/{id} - Buscar cliente por ID (RMM Nível 3 - HATEOAS)
	@GetMapping("/{id}")
	public ResponseEntity<EntityModel<ClienteDTO>> buscarClientePorId(@PathVariable Long id) {
		Optional<Cliente> cliente = clienteServico.buscarClientePorId(id);
		if (cliente.isPresent()) {
			ClienteDTO clienteDTO = hateoasService.adicionarLinksCliente(cliente.get());
			EntityModel<ClienteDTO> entityModel = EntityModel.of(clienteDTO);
			return ResponseEntity.ok(entityModel);
		}
		return ResponseEntity.notFound().build();
	}

	// POST /clientes - Criar novo cliente (RMM Nível 2 - Métodos HTTP corretos)
	@PostMapping
	public ResponseEntity<EntityModel<ClienteDTO>> criarCliente(@RequestBody Cliente cliente) {
		Cliente clienteCriado = clienteServico.criarCliente(cliente);
		ClienteDTO clienteDTO = hateoasService.adicionarLinksCliente(clienteCriado);
		EntityModel<ClienteDTO> entityModel = EntityModel.of(clienteDTO);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(entityModel);
	}

	// PUT /clientes/{id} - Atualizar cliente (RMM Nível 2 - Métodos HTTP corretos)
	@PutMapping("/{id}")
	public ResponseEntity<EntityModel<ClienteDTO>> atualizarCliente(@PathVariable Long id, @RequestBody Cliente cliente) {
		Cliente clienteAtualizado = clienteServico.atualizarCliente(id, cliente);
		if (clienteAtualizado != null) {
			ClienteDTO clienteDTO = hateoasService.adicionarLinksCliente(clienteAtualizado);
			EntityModel<ClienteDTO> entityModel = EntityModel.of(clienteDTO);
			return ResponseEntity.ok(entityModel);
		}
		return ResponseEntity.notFound().build();
	}

	// DELETE /clientes/{id} - Deletar cliente (RMM Nível 2 - Métodos HTTP corretos)
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletarCliente(@PathVariable Long id) {
		boolean deletado = clienteServico.deletarCliente(id);
		if (deletado) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}
}
