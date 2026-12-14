package br.com.estudos.primeiro_projeto_api.model;

import jakarta.persistence.Entity;

@Entity
public class Passageiro extends Pessoa{
    private Integer avaliacao;

    public int getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(int avaliacao) {
        this.avaliacao = avaliacao;
    }

    public Passageiro(Integer avaliacao, Long id, String nome, String cpf, String email, String telefone){
        super(id,nome,cpf,email,telefone);
        this.avaliacao = avaliacao;
    }

    @Override
    public void validarDadosEspecificos(){
        if (avaliacao == null || avaliacao < 1 || avaliacao > 5) {
            throw new IllegalArgumentException("Avaliação deve estar entre 1 e 5.");
        }
    }
}
