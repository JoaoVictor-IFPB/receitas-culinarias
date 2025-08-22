package model;

public interface EstadoReceita {
    EstadoReceita publicar();
    EstadoReceita arquivar();
    String getNome();
}

// Padrão: State
// Implementação: Interface que define transições de estado; cada classe representa um estado específico.
// Justificativa: Evita condicionais espalhadas e torna o comportamento da receita mais organizado e extensível.
