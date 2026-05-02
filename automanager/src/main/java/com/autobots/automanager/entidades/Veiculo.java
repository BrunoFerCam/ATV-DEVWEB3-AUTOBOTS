package com.autobots.automanager.entidades;

import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "veiculo")
public class Veiculo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String placa;
    
    @Column(nullable = false)
    private String marca;
    
    @Column(nullable = false)
    private String modelo;
    
    @Column
    private String cor;
    
    @Column
    private Integer anoFabricacao;
    
    @Column
    private Integer anoModelo;
    
    @Column
    private String chassi;
    
    @Column
    private String renavam;
    
    @Column
    private String combustivel;
    
    @Column
    private String categoria;
    
    @Column
    private Date dataCadastro;
    
    @Column
    private Date dataAtualizacao;
    
    @Column
    private boolean ativo = true;
    
    @ManyToOne
    @JoinColumn(name = "proprietario_id")
    private Usuario proprietario;
    
    @OneToMany(mappedBy = "veiculo", cascade = CascadeType.ALL)
    private List<Mercadoria> mercadorias;
    
    @OneToMany(mappedBy = "veiculo", cascade = CascadeType.ALL)
    private List<Servico> servicos;
} 