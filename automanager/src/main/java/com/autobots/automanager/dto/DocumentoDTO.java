package com.autobots.automanager.dto;

import org.springframework.hateoas.RepresentationModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class DocumentoDTO extends RepresentationModel<DocumentoDTO> {
    private Long id;
    private String tipo;
    private String numero;
} 