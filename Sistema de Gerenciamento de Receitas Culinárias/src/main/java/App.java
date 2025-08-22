import command.EditarReceitaCommand;
import factory.ReceitaFactory;
import model.Ingrediente;
import model.Receita;

import java.util.Arrays;
import java.util.List;

public class App {
    public static void main(String[] args) {
        // Ingredientes iniciais
        List<Ingrediente> ingredientesOriginais = Arrays.asList(
                new Ingrediente("Milho", "2 xícaras"),
                new Ingrediente("Leite", "1 xícara"),
                new Ingrediente("Açúcar", "1 xícara"),
                new Ingrediente("Farinha de trigo", "2 xícaras")
        );

        // Criando receita com a factory
        Receita receita = ReceitaFactory.criarReceita("Bolo de Milho", ingredientesOriginais);
        receita.setEstadoAtual("Publicado");

        System.out.println("✅ Receita criada: " + receita.getNome());

        // Ingredientes atualizados
        List<Ingrediente> ingredientesEditados = Arrays.asList(
                new Ingrediente("Milho verde", "2 xícaras"),
                new Ingrediente("Leite de coco", "1 xícara"),
                new Ingrediente("Açúcar mascavo", "1 xícara"),
                new Ingrediente("Farinha de milho", "2 xícaras")
        );

        // Editando receita
        EditarReceitaCommand editar = new EditarReceitaCommand(receita, "Bolo de Milho Cremoso", ingredientesEditados);
        editar.executar();

    }
}
