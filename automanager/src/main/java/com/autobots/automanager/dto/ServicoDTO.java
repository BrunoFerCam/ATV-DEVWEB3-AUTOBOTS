package com.autobots.automanager.dto;

import java.math.BigDecimal;
import java.util.Date;

import org.springframework.hateoas.RepresentationModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ServicoDTO extends RepresentationModel<ServicoDTO> {
    private Long id;
    private String nome;
    private String descricao;
    private String codigo;
    private String categoria;
    private BigDecimal preco;
    private String unidadeMedida;
    private Integer tempoEstimado;
    private Date dataCadastro;
    private Date dataAtualizacao;
    private boolean ativo;
    private UsuarioDTO usuario;
    private VeiculoDTO veiculo;
} 