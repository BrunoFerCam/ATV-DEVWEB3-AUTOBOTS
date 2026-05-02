package com.autobots.automanager.entidades;

import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "empresa")
public class Empresa {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String razaoSocial;
    
    @Column(nullable = false, unique = true)
    private String cnpj;
    
    @Column
    private String nomeFantasia;
    
    @Column
    private String inscricaoEstadual;
    
    @Column
    private String inscricaoMunicipal;
    
    @Column
    private String telefone;
    
    @Column
    private String email;
    
    @Column
    private String site;
    
    @Column(nullable = false)
    private Date dataCadastro;
    
    @Column
    private Date dataAtualizacao;
    
    @Column
    private boolean ativo = true;
    
    @OneToMany(mappedBy = "empresa", cascade = CascadeType.ALL)
    private List<Usuario> usuarios;
} 