package repository;

import model.Receita;

public interface ReceitaRepository {
    void salvar(Receita receita);
    void editar(Receita receita);
    void excluir(Receita receita);
}

// Padrão: Repository
// Implementação: Interface que define operações de persistência (salvar, editar, excluir).
// Justificativa: Abstrai o armazenamento, permitindo trocar a implementação sem afetar o restante do sistema.

