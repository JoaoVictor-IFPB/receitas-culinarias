package factory;

import model.Ingrediente;
import model.Receita;

import java.util.List;

public class ReceitaFactory {
    public static Receita criarReceita(String nome, List<Ingrediente> ingredientes) {
        return new Receita(nome, ingredientes);
    }
}

// Padrão: Factory
// Implementação: Método estático que encapsula a criação de objetos Receita.
// Justificativa: Centraliza a lógica de construção, evitando repetição e facilitando manutenção.
