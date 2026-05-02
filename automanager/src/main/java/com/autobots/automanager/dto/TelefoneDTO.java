package com.autobots.automanager.dto;

import org.springframework.hateoas.RepresentationModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class TelefoneDTO extends RepresentationModel<TelefoneDTO> {
    private Long id;
    private String ddd;
    private String numero;
} 