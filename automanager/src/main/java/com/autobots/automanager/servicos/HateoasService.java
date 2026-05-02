package com.autobots.automanager.servicos;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.autobots.automanager.controles.ClienteControle;
import com.autobots.automanager.controles.EmpresaControle;
import com.autobots.automanager.controles.DocumentoController;
import com.autobots.automanager.controles.EnderecoController;
import com.autobots.automanager.controles.MercadoriaControle;
import com.autobots.automanager.controles.ServicoController;
import com.autobots.automanager.controles.UsuarioControle;
import com.autobots.automanager.controles.TelefoneController;
import com.autobots.automanager.controles.VeiculoControle;
import com.autobots.automanager.dto.ClienteDTO;
import com.autobots.automanager.dto.EmpresaDTO;
import com.autobots.automanager.dto.DocumentoDTO;
import com.autobots.automanager.dto.EnderecoDTO;
import com.autobots.automanager.dto.MercadoriaDTO;
import com.autobots.automanager.dto.ServicoDTO;
import com.autobots.automanager.dto.UsuarioDTO;
import com.autobots.automanager.dto.TelefoneDTO;
import com.autobots.automanager.dto.VeiculoDTO;
import com.autobots.automanager.entidades.Cliente;
import com.autobots.automanager.entidades.Empresa;
import com.autobots.automanager.entidades.Documento;
import com.autobots.automanager.entidades.Endereco;
import com.autobots.automanager.entidades.Mercadoria;
import com.autobots.automanager.entidades.Servico;
import com.autobots.automanager.entidades.Usuario;
import com.autobots.automanager.entidades.Telefone;
import com.autobots.automanager.entidades.Veiculo;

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

        // Links HATEOAS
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

        // Links HATEOAS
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

        // Links HATEOAS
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

        // Links HATEOAS
        dto.add(linkTo(methodOn(TelefoneController.class).buscarTelefonePorId(telefone.getId())).withSelfRel());
        dto.add(linkTo(methodOn(TelefoneController.class).listarTodosTelefones()).withRel("telefones"));

        return dto;
    }

    public List<TelefoneDTO> adicionarLinksListaTelefones(List<Telefone> telefones) {
        return telefones.stream()
                .map(this::adicionarLinksTelefone)
                .collect(Collectors.toList());
    }

    public EmpresaDTO adicionarLinksEmpresa(Empresa empresa) {
        EmpresaDTO dto = new EmpresaDTO();
        dto.setId(empresa.getId());
        dto.setRazaoSocial(empresa.getRazaoSocial());
        dto.setCnpj(empresa.getCnpj());
        dto.setNomeFantasia(empresa.getNomeFantasia());
        dto.setInscricaoEstadual(empresa.getInscricaoEstadual());
        dto.setInscricaoMunicipal(empresa.getInscricaoMunicipal());
        dto.setTelefone(empresa.getTelefone());
        dto.setEmail(empresa.getEmail());
        dto.setSite(empresa.getSite());
        dto.setDataCadastro(empresa.getDataCadastro());
        dto.setDataAtualizacao(empresa.getDataAtualizacao());
        dto.setAtivo(empresa.isAtivo());
        dto.setUsuarios(empresa.getUsuarios() != null
                ? empresa.getUsuarios().stream().map(this::usuarioResumo).collect(Collectors.toList())
                : null);

        dto.add(linkTo(methodOn(EmpresaControle.class).buscarEmpresaPorId(empresa.getId())).withSelfRel());
        dto.add(linkTo(methodOn(EmpresaControle.class).listarTodasEmpresas()).withRel("empresas"));
        return dto;
    }

    public List<EmpresaDTO> adicionarLinksListaEmpresas(List<Empresa> empresas) {
        return empresas.stream().map(this::adicionarLinksEmpresa).collect(Collectors.toList());
    }

    public UsuarioDTO adicionarLinksUsuario(Usuario usuario) {
        UsuarioDTO dto = usuarioResumo(usuario);
        dto.setEndereco(usuario.getEndereco() != null ? adicionarLinksEndereco(usuario.getEndereco()) : null);
        dto.setDocumentos(usuario.getDocumentos() != null
                ? usuario.getDocumentos().stream().map(this::documentoResumo).collect(Collectors.toList())
                : null);
        dto.setTelefones(usuario.getTelefones() != null
                ? usuario.getTelefones().stream().map(this::telefoneResumo).collect(Collectors.toList())
                : null);
        dto.setVeiculos(usuario.getVeiculos() != null
                ? usuario.getVeiculos().stream().map(this::veiculoResumo).collect(Collectors.toList())
                : null);
        dto.setMercadorias(usuario.getMercadorias() != null
                ? usuario.getMercadorias().stream().map(this::mercadoriaResumo).collect(Collectors.toList())
                : null);
        dto.setServicos(usuario.getServicos() != null
                ? usuario.getServicos().stream().map(this::servicoResumo).collect(Collectors.toList())
                : null);

        dto.add(linkTo(methodOn(UsuarioControle.class).buscarUsuarioPorId(usuario.getId())).withSelfRel());
        dto.add(linkTo(methodOn(UsuarioControle.class).listarTodosUsuarios()).withRel("usuarios"));
        if (usuario.getEmpresa() != null) {
            dto.add(linkTo(methodOn(EmpresaControle.class).buscarEmpresaPorId(usuario.getEmpresa().getId())).withRel("empresa"));
        }
        return dto;
    }

    public List<UsuarioDTO> adicionarLinksListaUsuarios(List<Usuario> usuarios) {
        return usuarios.stream().map(this::adicionarLinksUsuario).collect(Collectors.toList());
    }

    public VeiculoDTO adicionarLinksVeiculo(Veiculo veiculo) {
        VeiculoDTO dto = veiculoResumo(veiculo);
        dto.setProprietario(veiculo.getProprietario() != null ? usuarioResumo(veiculo.getProprietario()) : null);
        dto.setMercadorias(veiculo.getMercadorias() != null
                ? veiculo.getMercadorias().stream().map(this::mercadoriaResumo).collect(Collectors.toList())
                : null);
        dto.setServicos(veiculo.getServicos() != null
                ? veiculo.getServicos().stream().map(this::servicoResumo).collect(Collectors.toList())
                : null);

        dto.add(linkTo(methodOn(VeiculoControle.class).buscarVeiculoPorId(veiculo.getId())).withSelfRel());
        dto.add(linkTo(methodOn(VeiculoControle.class).listarTodosVeiculos()).withRel("veiculos"));
        if (veiculo.getProprietario() != null) {
            dto.add(linkTo(methodOn(UsuarioControle.class).buscarUsuarioPorId(veiculo.getProprietario().getId())).withRel("proprietario"));
        }
        return dto;
    }

    public List<VeiculoDTO> adicionarLinksListaVeiculos(List<Veiculo> veiculos) {
        return veiculos.stream().map(this::adicionarLinksVeiculo).collect(Collectors.toList());
    }

    public MercadoriaDTO adicionarLinksMercadoria(Mercadoria mercadoria) {
        MercadoriaDTO dto = mercadoriaResumo(mercadoria);
        dto.setUsuario(mercadoria.getUsuario() != null ? usuarioResumo(mercadoria.getUsuario()) : null);
        dto.setVeiculo(mercadoria.getVeiculo() != null ? veiculoResumo(mercadoria.getVeiculo()) : null);

        dto.add(linkTo(methodOn(MercadoriaControle.class).buscarMercadoriaPorId(mercadoria.getId())).withSelfRel());
        dto.add(linkTo(methodOn(MercadoriaControle.class).listarTodasMercadorias()).withRel("mercadorias"));
        return dto;
    }

    public List<MercadoriaDTO> adicionarLinksListaMercadorias(List<Mercadoria> mercadorias) {
        return mercadorias.stream().map(this::adicionarLinksMercadoria).collect(Collectors.toList());
    }

    public ServicoDTO adicionarLinksServico(Servico servico) {
        ServicoDTO dto = servicoResumo(servico);
        dto.setUsuario(servico.getUsuario() != null ? usuarioResumo(servico.getUsuario()) : null);
        dto.setVeiculo(servico.getVeiculo() != null ? veiculoResumo(servico.getVeiculo()) : null);

        dto.add(linkTo(methodOn(ServicoController.class).buscarServicoPorId(servico.getId())).withSelfRel());
        dto.add(linkTo(methodOn(ServicoController.class).listarTodosServicos()).withRel("servicos"));
        return dto;
    }

    public List<ServicoDTO> adicionarLinksListaServicos(List<Servico> servicos) {
        return servicos.stream().map(this::adicionarLinksServico).collect(Collectors.toList());
    }

    private UsuarioDTO usuarioResumo(Usuario usuario) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(usuario.getId());
        dto.setNome(usuario.getNome());
        dto.setNomeSocial(usuario.getNomeSocial());
        dto.setEmail(usuario.getEmail());
        dto.setTelefone(usuario.getTelefone());
        dto.setDataNascimento(usuario.getDataNascimento());
        dto.setDataCadastro(usuario.getDataCadastro());
        dto.setDataAtualizacao(usuario.getDataAtualizacao());
        dto.setTipoUsuario(usuario.getTipoUsuario());
        dto.setAtivo(usuario.isAtivo());
        dto.setEmpresa(usuario.getEmpresa() != null ? empresaResumo(usuario.getEmpresa()) : null);
        return dto;
    }

    private EmpresaDTO empresaResumo(Empresa empresa) {
        EmpresaDTO dto = new EmpresaDTO();
        dto.setId(empresa.getId());
        dto.setRazaoSocial(empresa.getRazaoSocial());
        dto.setCnpj(empresa.getCnpj());
        dto.setNomeFantasia(empresa.getNomeFantasia());
        dto.setAtivo(empresa.isAtivo());
        return dto;
    }

    private VeiculoDTO veiculoResumo(Veiculo veiculo) {
        VeiculoDTO dto = new VeiculoDTO();
        dto.setId(veiculo.getId());
        dto.setPlaca(veiculo.getPlaca());
        dto.setMarca(veiculo.getMarca());
        dto.setModelo(veiculo.getModelo());
        dto.setCor(veiculo.getCor());
        dto.setAnoFabricacao(veiculo.getAnoFabricacao());
        dto.setAnoModelo(veiculo.getAnoModelo());
        dto.setChassi(veiculo.getChassi());
        dto.setRenavam(veiculo.getRenavam());
        dto.setCombustivel(veiculo.getCombustivel());
        dto.setCategoria(veiculo.getCategoria());
        dto.setDataCadastro(veiculo.getDataCadastro());
        dto.setDataAtualizacao(veiculo.getDataAtualizacao());
        dto.setAtivo(veiculo.isAtivo());
        return dto;
    }

    private MercadoriaDTO mercadoriaResumo(Mercadoria mercadoria) {
        MercadoriaDTO dto = new MercadoriaDTO();
        dto.setId(mercadoria.getId());
        dto.setNome(mercadoria.getNome());
        dto.setDescricao(mercadoria.getDescricao());
        dto.setCodigo(mercadoria.getCodigo());
        dto.setCategoria(mercadoria.getCategoria());
        dto.setMarca(mercadoria.getMarca());
        dto.setModelo(mercadoria.getModelo());
        dto.setPreco(mercadoria.getPreco());
        dto.setQuantidade(mercadoria.getQuantidade());
        dto.setUnidadeMedida(mercadoria.getUnidadeMedida());
        dto.setDataCadastro(mercadoria.getDataCadastro());
        dto.setDataAtualizacao(mercadoria.getDataAtualizacao());
        dto.setAtivo(mercadoria.isAtivo());
        return dto;
    }

    private ServicoDTO servicoResumo(Servico servico) {
        ServicoDTO dto = new ServicoDTO();
        dto.setId(servico.getId());
        dto.setNome(servico.getNome());
        dto.setDescricao(servico.getDescricao());
        dto.setCodigo(servico.getCodigo());
        dto.setCategoria(servico.getCategoria());
        dto.setPreco(servico.getPreco());
        dto.setUnidadeMedida(servico.getUnidadeMedida());
        dto.setTempoEstimado(servico.getTempoEstimado());
        dto.setDataCadastro(servico.getDataCadastro());
        dto.setDataAtualizacao(servico.getDataAtualizacao());
        dto.setAtivo(servico.isAtivo());
        return dto;
    }

    private DocumentoDTO documentoResumo(Documento documento) {
        DocumentoDTO dto = new DocumentoDTO();
        dto.setId(documento.getId());
        dto.setTipo(documento.getTipo());
        dto.setNumero(documento.getNumero());
        return dto;
    }

    private TelefoneDTO telefoneResumo(Telefone telefone) {
        TelefoneDTO dto = new TelefoneDTO();
        dto.setId(telefone.getId());
        dto.setDdd(telefone.getDdd());
        dto.setNumero(telefone.getNumero());
        return dto;
    }
} 