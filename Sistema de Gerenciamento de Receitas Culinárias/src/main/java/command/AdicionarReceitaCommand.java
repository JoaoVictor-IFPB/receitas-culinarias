package command;

import model.Receita;
import repository.ReceitaRepository;

public class AdicionarReceitaCommand implements Command {
    private Receita receita;
    private ReceitaRepository repositorio;

    public AdicionarReceitaCommand(Receita receita, ReceitaRepository repositorio) {
        this.receita = receita;
        this.repositorio = repositorio;
    }

    @Override
    public void executar() {
        repositorio.salvar(receita);
        System.out.println("Receita adicionada: " + receita.getNome());
    }
}
