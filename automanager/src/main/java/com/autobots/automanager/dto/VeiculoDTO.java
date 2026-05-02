package com.autobots.automanager.dto;

import java.util.Date;
import java.util.List;

import org.springframework.hateoas.RepresentationModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class VeiculoDTO extends RepresentationModel<VeiculoDTO> {
    private Long id;
    private String placa;
    private String marca;
    private String modelo;
    private String cor;
    private Integer anoFabricacao;
    private Integer anoModelo;
    private String chassi;
    private String renavam;
    private String combustivel;
    private String categoria;
    private Date dataCadastro;
    private Date dataAtualizacao;
    private boolean ativo;
    private UsuarioDTO proprietario;
    private List<MercadoriaDTO> mercadorias;
    private List<ServicoDTO> servicos;
} 