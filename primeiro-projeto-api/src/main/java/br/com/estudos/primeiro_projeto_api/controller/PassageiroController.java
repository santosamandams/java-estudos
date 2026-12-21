package br.com.estudos.primeiro_projeto_api.controller;

import br.com.estudos.primeiro_projeto_api.model.Passageiro;
import br.com.estudos.primeiro_projeto_api.service.PassageiroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/passageiros")
public class PassageiroController {

    private final PassageiroService service;

    public PassageiroController(PassageiroService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Passageiro> cadastrarPassageiro(@Valid @RequestBody Passageiro passageiro) {
        Passageiro passageiroSalvo = service.cadastrarPassageiro(passageiro);
        return ResponseEntity.status(HttpStatus.CREATED).body(passageiroSalvo);
    }

    @GetMapping
    public ResponseEntity<List<Passageiro>> listarPassageiros(){
        List<Passageiro> listaPassageiro = service.listarPassageiros();
        return ResponseEntity.status(HttpStatus.OK).body(listaPassageiro);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Passageiro> buscarPorId(@PathVariable Long id){
        Optional<Passageiro> passageiro = service.buscarPorId(id);
        if (passageiro.isPresent()) {
            return ResponseEntity.status(HttpStatus.OK).body(passageiro.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Passageiro> atualizarPassageiro(@PathVariable Long id, @Valid @RequestBody Passageiro passageiro) {
        Optional<Passageiro> passageiroOptional = service.atualizarPassageiro(id, passageiro);
        if (passageiroOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.OK).body(passageiroOptional.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirPassageiro(@PathVariable Long id) {
        boolean passageiroExcluido = service.excluirPassageiro(id);
        if (passageiroExcluido) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
