package com.autobots.automanager.servicos;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;
import org.springframework.stereotype.Service;

import com.autobots.automanager.controles.ClienteControle;
import com.autobots.automanager.controles.DocumentoController;
import com.autobots.automanager.controles.EnderecoController;
import com.autobots.automanager.controles.TelefoneController;
import com.autobots.automanager.dto.ClienteDTO;
import com.autobots.automanager.dto.DocumentoDTO;
import com.autobots.automanager.dto.EnderecoDTO;
import com.autobots.automanager.dto.TelefoneDTO;
import com.autobots.automanager.entidades.Cliente;
import com.autobots.automanager.entidades.Documento;
import com.autobots.automanager.entidades.Endereco;
import com.autobots.automanager.entidades.Telefone;

@Service
public class HateoasService {

    public ClienteDTO adicionarLinksCliente(Cliente cliente) {
        ClienteDTO dto = new ClienteDTO();
        dto.setId(cliente.getId());
        dto.setNome(cliente.getNome());
        dto.setNomeSocial(cliente.getNomeSocial());
        dto.setDataNascimento(cliente.getDataNascimento());
        dto.setDataCadastro(cliente.getDataCadastro());
        dto.setEndereco(cliente.getEndereco());
        dto.setDocumentos(cliente.getDocumentos());
        dto.setTelefones(cliente.getTelefones());

        dto.add(linkTo(methodOn(ClienteControle.class).buscarClientePorId(cliente.getId())).withSelfRel());
        dto.add(linkTo(methodOn(ClienteControle.class).listarTodosClientes()).withRel("clientes"));
        
        if (cliente.getEndereco() != null) {
            dto.add(linkTo(methodOn(EnderecoController.class).buscarEnderecoPorId(cliente.getEndereco().getId())).withRel("endereco"));
        }
        
        if (cliente.getDocumentos() != null && !cliente.getDocumentos().isEmpty()) {
            dto.add(linkTo(methodOn(DocumentoController.class).listarTodosDocumentos()).withRel("documentos"));
        }
        
        if (cliente.getTelefones() != null && !cliente.getTelefones().isEmpty()) {
            dto.add(linkTo(methodOn(TelefoneController.class).listarTodosTelefones()).withRel("telefones"));
        }

        return dto;
    }

    public List<ClienteDTO> adicionarLinksListaClientes(List<Cliente> clientes) {
        return clientes.stream()
                .map(this::adicionarLinksCliente)
                .collect(Collectors.toList());
    }

    public DocumentoDTO adicionarLinksDocumento(Documento documento) {
        DocumentoDTO dto = new DocumentoDTO();
        dto.setId(documento.getId());
        dto.setTipo(documento.getTipo());
        dto.setNumero(documento.getNumero());

        dto.add(linkTo(methodOn(DocumentoController.class).buscarDocumentoPorId(documento.getId())).withSelfRel());
        dto.add(linkTo(methodOn(DocumentoController.class).listarTodosDocumentos()).withRel("documentos"));

        return dto;
    }

    public List<DocumentoDTO> adicionarLinksListaDocumentos(List<Documento> documentos) {
        return documentos.stream()
                .map(this::adicionarLinksDocumento)
                .collect(Collectors.toList());
    }

    public EnderecoDTO adicionarLinksEndereco(Endereco endereco) {
        EnderecoDTO dto = new EnderecoDTO();
        dto.setId(endereco.getId());
        dto.setEstado(endereco.getEstado());
        dto.setCidade(endereco.getCidade());
        dto.setBairro(endereco.getBairro());
        dto.setRua(endereco.getRua());
        dto.setNumero(endereco.getNumero());
        dto.setCodigoPostal(endereco.getCodigoPostal());
        dto.setInformacoesAdicionais(endereco.getInformacoesAdicionais());

        dto.add(linkTo(methodOn(EnderecoController.class).buscarEnderecoPorId(endereco.getId())).withSelfRel());
        dto.add(linkTo(methodOn(EnderecoController.class).listarTodosEnderecos()).withRel("enderecos"));

        return dto;
    }

    public List<EnderecoDTO> adicionarLinksListaEnderecos(List<Endereco> enderecos) {
        return enderecos.stream()
                .map(this::adicionarLinksEndereco)
                .collect(Collectors.toList());
    }

    public TelefoneDTO adicionarLinksTelefone(Telefone telefone) {
        TelefoneDTO dto = new TelefoneDTO();
        dto.setId(telefone.getId());
        dto.setDdd(telefone.getDdd());
        dto.setNumero(telefone.getNumero());

        dto.add(linkTo(methodOn(TelefoneController.class).buscarTelefonePorId(telefone.getId())).withSelfRel());
        dto.add(linkTo(methodOn(TelefoneController.class).listarTodosTelefones()).withRel("telefones"));

        return dto;
    }

    public List<TelefoneDTO> adicionarLinksListaTelefones(List<Telefone> telefones) {
        return telefones.stream()
                .map(this::adicionarLinksTelefone)
                .collect(Collectors.toList());
    }
} 