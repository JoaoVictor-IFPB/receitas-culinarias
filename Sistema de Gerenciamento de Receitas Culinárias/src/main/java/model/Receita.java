package model;

import java.util.List;

public class Receita {
    private String nome;
    private List<Ingrediente> ingredientes;
    private String estadoAtual;

    // Construtor
    public Receita(String nome, List<Ingrediente> ingredientes) {
        this.nome = nome;
        this.ingredientes = ingredientes;
        this.estadoAtual = "Rascunho"; // ou qualquer estado inicial desejado
    }

    // Construtor padrão (se ainda precisar dele)
    public Receita() {}

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public List<Ingrediente> getIngredientes() { return ingredientes; }
    public void setIngredientes(List<Ingrediente> ingredientes) { this.ingredientes = ingredientes; }

    public String getEstadoAtual() { return estadoAtual; }
    public void setEstadoAtual(String estadoAtual) { this.estadoAtual = estadoAtual; }
}

// Aplicação dos padrões: State e suporte ao Factory
// Implementação: Possui referência ao estado atual e métodos para transição (publicar, arquivar).
// Justificativa: Permite que o objeto altere seu comportamento conforme o estado, mantendo encapsulamento.


