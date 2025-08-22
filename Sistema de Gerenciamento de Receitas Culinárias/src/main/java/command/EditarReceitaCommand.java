package command;

import model.Ingrediente;
import model.Receita;

import java.util.List;
import java.util.stream.Collectors;

public class EditarReceitaCommand {

    private Receita receita;
    private String novoNome;
    private List<Ingrediente> novosIngredientes;

    public EditarReceitaCommand(Receita receita, String novoNome, List<Ingrediente> novosIngredientes) {
        this.receita = receita;
        this.novoNome = novoNome;
        this.novosIngredientes = novosIngredientes;
    }

    public void executar() {
        // Clonar receita original
        Receita receitaAntes = clonarReceita(receita);

        // Aplicar alterações
        receita.setNome(novoNome);
        receita.setIngredientes(novosIngredientes);

        // Exibir comparação
        System.out.println("📝 Receita editada: " + receita.getNome());
        System.out.println("\n📂 Receita anterior:\n" + formatarReceita(receitaAntes));
        System.out.println("\n📁 Receita atual:\n" + formatarReceita(receita));
    }

    private Receita clonarReceita(Receita original) {
        Receita clone = new Receita();
        clone.setNome(original.getNome());
        clone.setIngredientes(
                original.getIngredientes().stream()
                        .map(i -> new Ingrediente(i.getNome(), i.getQuantidade()))
                        .collect(Collectors.toList())
        );
        clone.setEstadoAtual(original.getEstadoAtual());
        return clone;
    }

    private String formatarReceita(Receita r) {
        String ingredientesFormatados = r.getIngredientes().stream()
                .map(i -> i.getQuantidade() + " de " + i.getNome())
                .collect(Collectors.joining(", "));

        return "Nome: " + r.getNome() + "\n" +
                "Ingredientes: " + ingredientesFormatados + "\n" +
                "Estado: " + r.getEstadoAtual();
    }
}
