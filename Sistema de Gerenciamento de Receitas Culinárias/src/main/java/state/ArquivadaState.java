package state;

import model.EstadoReceita;

public class ArquivadaState implements EstadoReceita {
    @Override
    public EstadoReceita publicar() {
        return new PublicadaState();
    }

    @Override
    public EstadoReceita arquivar() {
        return this;
    }

    @Override
    public String getNome() {
        return "Arquivada";
    }
}
