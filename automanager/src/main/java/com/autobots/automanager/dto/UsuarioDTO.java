package com.autobots.automanager.dto;

import java.util.Date;
import java.util.List;

import org.springframework.hateoas.RepresentationModel;

import com.autobots.automanager.entidades.Usuario.TipoUsuario;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class UsuarioDTO extends RepresentationModel<UsuarioDTO> {
    private Long id;
    private String nome;
    private String nomeSocial;
    private String email;
    private String telefone;
    private Date dataNascimento;
    private Date dataCadastro;
    private Date dataAtualizacao;
    private TipoUsuario tipoUsuario;
    private boolean ativo;
    private EmpresaDTO empresa;
    private EnderecoDTO endereco;
    private List<DocumentoDTO> documentos;
    private List<TelefoneDTO> telefones;
    private List<VeiculoDTO> veiculos;
    private List<MercadoriaDTO> mercadorias;
    private List<ServicoDTO> servicos;
} 