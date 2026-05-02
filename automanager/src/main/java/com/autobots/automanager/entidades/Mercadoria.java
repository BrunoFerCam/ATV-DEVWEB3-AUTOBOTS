package com.autobots.automanager.entidades;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "mercadoria")
public class Mercadoria {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String nome;
    
    @Column
    private String descricao;
    
    @Column
    private String codigo;
    
    @Column
    private String categoria;
    
    @Column
    private String marca;
    
    @Column
    private String modelo;
    
    @Column
    private BigDecimal preco;
    
    @Column
    private Integer quantidade;
    
    @Column
    private String unidadeMedida;
    
    @Column
    private Date dataCadastro;
    
    @Column
    private Date dataAtualizacao;
    
    @Column
    private boolean ativo = true;
    
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;
    
    @ManyToOne
    @JoinColumn(name = "veiculo_id")
    private Veiculo veiculo;
} 