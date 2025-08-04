package com.luna.sua_rifa.dtos;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class RifaDTO {
    private Long id;
    private String titulo;
    private Integer quantidadeNumeros;
    private BigDecimal valorUnitario;
    private LocalDate dataSorteio;
    private String premio;
    private String descricao;
}
