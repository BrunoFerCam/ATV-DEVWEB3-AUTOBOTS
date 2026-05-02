package com.autobots.automanager.dto;

import java.math.BigDecimal;
import java.util.Date;

import org.springframework.hateoas.RepresentationModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class MercadoriaDTO extends RepresentationModel<MercadoriaDTO> {
    private Long id;
    private String nome;
    private String descricao;
    private String codigo;
    private String categoria;
    private String marca;
    private String modelo;
    private BigDecimal preco;
    private Integer quantidade;
    private String unidadeMedida;
    private Date dataCadastro;
    private Date dataAtualizacao;
    private boolean ativo;
    private UsuarioDTO usuario;
    private VeiculoDTO veiculo;
} 