package br.com.brunootavio.auto_escola_3espv.model;

import br.com.brunootavio.auto_escola_3espv.dto.Especialidade;
import br.com.brunootavio.auto_escola_3espv.dto.DadosCadastroIntrutor;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity(name = "instrutor")
@Table(name = "instrutores")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@EqualsAndHashCode(of = "id")
public class Instrutor {
    //generic não aceita int
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String cnh;

    @Enumerated(EnumType.STRING)
    private Especialidade especialidade;

    @Embedded
    private Endereco endereco;

    public Instrutor(@Valid DadosCadastroIntrutor dado) {
        this.name = dado.name();
        this.email = dado.email();
        this.cnh = dado.cnh();
        this.especialidade = dado.especialidade();
        this.endereco = new Endereco(dado.endereco());
    }
}
