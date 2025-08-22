package command;

import model.Receita;
import repository.ReceitaRepository;

public class ExcluirReceitaCommand implements Command {
    private Receita receita;
    private ReceitaRepository repositorio;

    public ExcluirReceitaCommand(Receita receita, ReceitaRepository repositorio) {
        this.receita = receita;
        this.repositorio = repositorio;
    }

    @Override
    public void executar() {
        repositorio.excluir(receita);
        System.out.println("Receita excluída: " + receita.getNome());
    }
}
