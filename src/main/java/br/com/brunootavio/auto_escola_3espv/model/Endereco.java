package br.com.brunootavio.auto_escola_3espv.model;

import br.com.brunootavio.auto_escola_3espv.dto.DadosEndereco;
import jakarta.persistence.Embeddable;

@Embeddable
public class Endereco {
    private String logradouro;
    private String numero;
    private String complemento;
    private String bairro;
    private String cidade;
    private String uf;
    private String cep;

    public Endereco(DadosEndereco dado) {
        this.logradouro = dado.logradouro();
        this.numero = dado.numero();
        this.complemento = dado.complemento();
        this.bairro = dado.bairro();
        this.cidade = dado.cidade();
        this.uf = dado.uf();
        this.cep = dado.cep();
    }
}
