package br.com.brunootavio.auto_escola_3espv.controller;

import br.com.brunootavio.auto_escola_3espv.dto.DadosAtualizacaoInstrutor;
import br.com.brunootavio.auto_escola_3espv.dto.DadosCadastroIntrutor;
import br.com.brunootavio.auto_escola_3espv.dto.DadosListagemInstrutor;
import br.com.brunootavio.auto_escola_3espv.model.Instrutor;
import br.com.brunootavio.auto_escola_3espv.repository.IntrutorRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/instrutor")
public class InstrutorController {
    @Autowired
    private IntrutorRepository repository;


    @PostMapping
    @Transactional
    public void cadastrarInstrutor(@RequestBody @Valid DadosCadastroIntrutor dado) {
        Instrutor instrutor = new Instrutor(dado);
        repository.save(instrutor);
    }

    @GetMapping
    public Page<DadosListagemInstrutor> listarInstrutor(@PageableDefault Pageable pegeable) {
        return repository.findAll(pegeable).map(DadosListagemInstrutor::new);
    }

    @Transactional
    @PutMapping
    public void atualizarInstrutor(@RequestBody @Valid DadosAtualizacaoInstrutor dados) {
        Instrutor instrutor = repository.getReferenceById(dados.id());

    }
}
