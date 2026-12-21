package br.com.estudos.primeiro_projeto_api.service;

import br.com.estudos.primeiro_projeto_api.model.Motorista;
import br.com.estudos.primeiro_projeto_api.model.Pessoa;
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
        motorista.validarDadosEspecificos();
        return repository.save(motorista);
    }

    public List<Motorista> listarMotoristas(){
        return repository.findAll();
    }

    public Optional<Motorista> buscarPorId(Long id){
        return repository.findById(id);
    }

    public Optional<Motorista> atualizarMotorista(Long id, Motorista dadosNovos) {
        Optional<Motorista> motoristaOptional = repository.findById(id);
        if (motoristaOptional.isPresent()) {
            Motorista motoristaExistente = motoristaOptional.get();
            motoristaExistente.setNome(dadosNovos.getNome());
            motoristaExistente.setCpf(dadosNovos.getCpf());
            motoristaExistente.setEmail(dadosNovos.getEmail());
            motoristaExistente.setTelefone(dadosNovos.getTelefone());
            motoristaExistente.setNumeroCnh(dadosNovos.getNumeroCnh());
            motoristaExistente.setCategoriaCnh(dadosNovos.getCategoriaCnh());
            return Optional.of(repository.save(motoristaExistente));
        }
        return Optional.empty();
    }

    public boolean excluirMotorista(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
