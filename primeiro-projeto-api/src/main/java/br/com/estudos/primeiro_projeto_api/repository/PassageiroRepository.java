package br.com.estudos.primeiro_projeto_api.repository;

import br.com.estudos.primeiro_projeto_api.model.Passageiro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassageiroRepository extends JpaRepository<Passageiro, Long> {
}
