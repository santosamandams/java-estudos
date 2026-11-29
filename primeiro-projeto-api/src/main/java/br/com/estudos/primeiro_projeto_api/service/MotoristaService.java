package br.com.estudos.primeiro_projeto_api.service;

import br.com.estudos.primeiro_projeto_api.model.Motorista;
import br.com.estudos.primeiro_projeto_api.repository.MotoristaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MotoristaService {
    private final MotoristaRepository repository;

    public MotoristaService(MotoristaRepository repository) {
        this.repository = repository;
    }

    public Motorista cadastrarMotorista(Motorista motorista) {
        return repository.save(motorista);

    }

    public List<Motorista> listarMotoristas(){
        return repository.findAll();
    }

    public Optional<Motorista> buscarPorId(Long id){
        return repository.findById(id);
    }

    //
//- POST /api/motoristas — cadastrar motorista (201 Created).
//            - GET /api/motoristas — listar todos (200 OK).
//    GET /api/motoristas/(id} - consultar pelo ID (200 OK ou 404 Not Found).
//PUT /api/motoristas/(id} — atualizar pelo ID (200 OK ou 404 Not Found).
//        - DELETE /api/motoristas/{id} - excluir pelo ID (204 No Content ou 404 Not Found).



}
