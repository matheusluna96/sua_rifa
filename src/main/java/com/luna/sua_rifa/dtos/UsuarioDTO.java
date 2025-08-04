package com.luna.sua_rifa.dtos;

import lombok.Data;

import java.util.List;

@Data
public class UsuarioDTO {
    private Long id;
    private String nome;
    private String email;
    private List<RifaDTO> rifas;
}
