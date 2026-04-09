package br.com.brunootavio.auto_escola_3espv.dto;

import jakarta.validation.constraints.NotNull;

public record DadosAtualizacaoInstrutor(
        @NotNull
        Long id,
        String name,
        String email,
        Especialidade especialidade,
        DadosEndereco endereco) {
}
