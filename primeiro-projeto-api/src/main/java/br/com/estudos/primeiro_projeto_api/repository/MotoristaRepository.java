package br.com.estudos.primeiro_projeto_api.repository;

import br.com.estudos.primeiro_projeto_api.model.Motorista;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MotoristaRepository extends JpaRepository<Motorista, Long>{

}
