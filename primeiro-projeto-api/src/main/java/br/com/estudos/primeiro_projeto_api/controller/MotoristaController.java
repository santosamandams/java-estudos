package br.com.estudos.primeiro_projeto_api.controller;

import br.com.estudos.primeiro_projeto_api.model.Motorista;
import br.com.estudos.primeiro_projeto_api.service.MotoristaService;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/motoristas")
public class MotoristaController {

    private final MotoristaService service;

    public MotoristaController(MotoristaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Motorista> cadastrarMotorista(@RequestBody Motorista motorista) {
        Motorista motoristaSalvo = service.cadastrarMotorista(motorista);
        return ResponseEntity.status(HttpStatus.CREATED).body(motoristaSalvo);
    }
    @GetMapping
    public ResponseEntity<List<Motorista>> listarMotoristas(){
        List<Motorista> listaMotorista = service.listarMotoristas();
        return ResponseEntity.status(HttpStatus.OK).body(listaMotorista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Motorista> buscarPorId(@PathVariable Long id){
       Optional<Motorista> motorista = service.buscarPorId(id);
        if (motorista.isPresent()) {
            return ResponseEntity.status(HttpStatus.OK).body(motorista.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Motorista> atualizarMotorista(@PathVariable Long id, @RequestBody Motorista motorista) {
        Optional<Motorista> motoristaOptional = service.atualizarMotorista(id, motorista);
        if (motoristaOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.OK).body(motoristaOptional.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirMotorista(@PathVariable Long id) {
        boolean excluido = service.excluirMotorista(id);
        if (excluido) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
