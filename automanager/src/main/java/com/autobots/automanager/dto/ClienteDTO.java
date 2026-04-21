package com.autobots.automanager.dto;

import java.util.Date;
import java.util.List;

import org.springframework.hateoas.RepresentationModel;

import com.autobots.automanager.entidades.Documento;
import com.autobots.automanager.entidades.Endereco;
import com.autobots.automanager.entidades.Telefone;

import lombok.Data;
import lombok.EqualsAndHashCode;

// Águinha, o cliente mais rápido do oeste!

@Data
@EqualsAndHashCode(callSuper = true)
public class ClienteDTO extends RepresentationModel<ClienteDTO> {
    private Long id;
    private String nome;
    private String nomeSocial;
    private Date dataNascimento;
    private Date dataCadastro;
    private Endereco endereco;
    private List<Documento> documentos;
    private List<Telefone> telefones;
} 