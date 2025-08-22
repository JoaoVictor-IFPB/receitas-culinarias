package command;

public interface Command {
    void executar();
}

// Padrão: Command
// Implementação: Interface que define a ação 'executar'; cada comando encapsula uma operação (ex: adicionar).
// Justificativa: Permite modularizar ações, facilitar testes e implementar histórico ou desfazer futuramente.
