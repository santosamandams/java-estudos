package br.com.estudos.primeiro_projeto_api.service;

import br.com.estudos.primeiro_projeto_api.model.Passageiro;
import br.com.estudos.primeiro_projeto_api.repository.PassageiroRepository;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PassageiroService {
    private final PassageiroRepository repository;
    private final Clock clock;

    public PassageiroService(PassageiroRepository repository, Clock clock) {
        this.repository = repository;
        this.clock = clock;
    }

    public Passageiro cadastrarPassageiro(Passageiro passageiro) {
        passageiro.validarDadosEspecificos();
        passageiro.setDataCadastro(LocalDateTime.now(clock));
        return repository.save(passageiro);
    }

    public List<Passageiro> listarPassageiros(){
        return repository.findAll();
    }

    public Optional<Passageiro> buscarPorId(Long id){
        return repository.findById(id);
    }

    public Optional<Passageiro> atualizarPassageiro(Long id, Passageiro dadosNovos) {
        Optional<Passageiro> passageiroOptional = repository.findById(id);
        if (passageiroOptional.isPresent()) {
            Passageiro passageiroExistente = passageiroOptional.get();
            passageiroExistente.setNome(dadosNovos.getNome());
            passageiroExistente.setCpf(dadosNovos.getCpf());
            passageiroExistente.setEmail(dadosNovos.getEmail());
            passageiroExistente.setTelefone(dadosNovos.getTelefone());
            passageiroExistente.setAvaliacao(dadosNovos.getAvaliacao());
            return Optional.of(repository.save(passageiroExistente));
        }
        return Optional.empty();
    }

    public boolean excluirPassageiro(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
