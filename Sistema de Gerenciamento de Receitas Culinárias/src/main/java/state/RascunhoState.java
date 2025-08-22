package state;

import model.EstadoReceita;

public class RascunhoState implements EstadoReceita {
    @Override
    public EstadoReceita publicar() {
        return new PublicadaState();
    }

    @Override
    public EstadoReceita arquivar() {
        return new ArquivadaState();
    }

    @Override
    public String getNome() {
        return "Rascunho";
    }
}
