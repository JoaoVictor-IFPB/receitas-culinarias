package state;

import model.EstadoReceita;

public class PublicadaState implements EstadoReceita {
    @Override
    public EstadoReceita publicar() {
        return this;
    }

    @Override
    public EstadoReceita arquivar() {
        return new ArquivadaState();
    }

    @Override
    public String getNome() {
        return "Publicada";
    }
}
