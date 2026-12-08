
import java.util.Scanner;


    public class Main {


   public static void main (String[]args) {

       Scanner scanner = new Scanner(System.in);

       //Ativa a função do sistema de ler o que o usuário vai digitar

       System.out.println("-------------------------------");
       System.out.println("-----------DEV DIÁRIO----------");
       System.out.println("-------------------------------");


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
