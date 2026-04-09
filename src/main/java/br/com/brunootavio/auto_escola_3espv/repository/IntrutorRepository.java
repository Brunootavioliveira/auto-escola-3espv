package br.com.brunootavio.auto_escola_3espv.repository;

import br.com.brunootavio.auto_escola_3espv.model.Instrutor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IntrutorRepository extends JpaRepository<Instrutor, Long> {
    List<Instrutor> findAll(Instrutor instrutor);
}
