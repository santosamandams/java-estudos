package br.com.estudos.primeiro_projeto_api.model;

import jakarta.persistence.Entity;
import java.time.LocalDateTime;

@Entity
public class Passageiro extends Pessoa{
    private Integer avaliacao;
    private LocalDateTime dataCadastro;

    public Passageiro(Integer avaliacao, LocalDateTime dataCadastro,Long id, String nome, String cpf, String email, String telefone){
        super(id,nome,cpf,email,telefone);
        this.avaliacao = avaliacao;
        this.dataCadastro = dataCadastro;
    }

    public Passageiro() {}

    public Integer getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(int avaliacao) {
        this.avaliacao = avaliacao;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    @Override
    public void validarDadosEspecificos(){
        if (avaliacao == null || avaliacao < 1 || avaliacao > 5) {
            throw new IllegalArgumentException("Avaliação deve estar entre 1 e 5.");
        }
    }
}
