package br.com.brunootavio.auto_escola_3espv.dto;

import br.com.brunootavio.auto_escola_3espv.model.Instrutor;

public record DadosListagemInstrutor(Long id, String nome, String email, Especialidade especialidade) {
    public DadosListagemInstrutor(Instrutor instrutor) {
        this(instrutor.getId(),
                instrutor.getName(),
                instrutor.getEmail(),
                instrutor.getEspecialidade());
    }
}
