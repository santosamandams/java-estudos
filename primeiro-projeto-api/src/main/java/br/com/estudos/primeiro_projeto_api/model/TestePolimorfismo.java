package br.com.estudos.primeiro_projeto_api.model;

import java.util.List;

public class TestePolimorfismo {
    public static void main(String[] args) {
        Pessoa motorista = new Motorista(1L, "Jorge", "0987654321", "jorge.moto@test.com", "099999999", "99999999999993", "B");
        Pessoa passageiro = new Passageiro(2, 1L, "Andrea", "12345678900", "andre.pass@test.com", "11000009999");

        List<Pessoa> pessoas = List.of(motorista, passageiro);

        for (Pessoa pessoa : pessoas) {
            pessoa.validarDadosEspecificos();
        }

        System.out.println("Todas as validações específicas passaram!");
    }
}
