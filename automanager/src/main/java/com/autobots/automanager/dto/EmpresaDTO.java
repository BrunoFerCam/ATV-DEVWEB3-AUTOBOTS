package com.autobots.automanager.dto;

import java.util.Date;
import java.util.List;

import org.springframework.hateoas.RepresentationModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class EmpresaDTO extends RepresentationModel<EmpresaDTO> {
    private Long id;
    private String razaoSocial;
    private String cnpj;
    private String nomeFantasia;
    private String inscricaoEstadual;
    private String inscricaoMunicipal;
    private String telefone;
    private String email;
    private String site;
    private Date dataCadastro;
    private Date dataAtualizacao;
    private boolean ativo;
    private List<UsuarioDTO> usuarios;
} 