// ============================================================
// IMPORTAÇÕES: "ferramentas emprestadas" do Java.
// Sem elas, o programa não conhece a lista nem o leitor de teclado.
// ============================================================
import java.util.ArrayList; // ferramenta para criar listas que crescem
import java.util.Scanner;   // ferramenta para ler o que o usuário digita


// ============================================================
// A "FICHA" DA TAREFA
// Pense numa ficha de papel: cada tarefa tem um texto escrito
// nela e uma caixinha para marcar se já foi feita.
// ============================================================
class Tarefa {

    // O texto da tarefa (ex.: "Estudar Java")
    String descricao;

    // A "lâmpada": true = tarefa feita, false = tarefa pendente
    boolean concluida;

    // Esta parte é o "molde" que cria uma ficha nova.
    // Ao criar, já recebemos o texto da tarefa.
    Tarefa(String descricao) {
        this.descricao = descricao; // guarda o texto na ficha
        this.concluida = false;     // toda tarefa nova começa pendente
    }
}

       Scanner scanner = new Scanner(System.in);

       //Ativa a função do sistema de ler o que o usuário vai digitar

       System.out.println("-------------------------------");
       System.out.println("-----------DEV DIÁRIO----------");
       System.out.println("-------------------------------");

// ============================================================
// A CLASSE PRINCIPAL: o "prédio" onde o programa mora
// ============================================================
public class Main {

       //Cabeçalho

       System.out.println("1 - Cadastrar tarefa");
       System.out.println("2- Listar tarefas");
       System.out.println("3 - Concluir tarefa");
       System.out.println("4 - Excluir tarefa");
       System.out.println("0 - Sair");

       //Listagem de dados para o usuário escolher

       System.out.println("-------------------------------");
       // Mostramos uma mensagem solicitando uma escolha.
       System.out.println("Escolha uma opcao:");

       // Criamos uma variável chamada 'opcao'.
       // Ela vai guardar o número digitado pelo usuário.
       int opcao = scanner.nextInt();

       // Mostramos na tela qual foi a opção escolhida.
       System.out.println("Voce escolheu a opcao: " + opcao);

       // Fechamos o Scanner após terminar de utilizá-lo.
       scanner.close();
   }
    }
