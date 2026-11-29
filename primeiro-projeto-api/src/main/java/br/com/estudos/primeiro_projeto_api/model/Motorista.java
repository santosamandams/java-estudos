package br.com.estudos.primeiro_projeto_api.model;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Motorista extends Pessoa {

    @NotBlank(message = "O numero da CNH é obrigatório")
    private String numeroCnh;

    @NotBlank(message = "A categoria da CNH é obrigatório")
    private String categoriaCnh;

    public Motorista() {
    }

    public Motorista(Long id, String nome, String cpf, String email, String telefone, String numeroCnh, String categoriaCnh) {
        super(id, nome, cpf, email, telefone);
        this.numeroCnh = numeroCnh;
        this.categoriaCnh = categoriaCnh;
    }

    public String getNumeroCnh() {
        return numeroCnh;
    }

    public String getCategoriaCnh() {
        return categoriaCnh;
    }

    public void setNumeroCnh(String numeroCnh) {
        this.numeroCnh = numeroCnh;
    }

    public void setCategoriaCnh(String categoriaCnh) {
        this.categoriaCnh = categoriaCnh;
    }
}
