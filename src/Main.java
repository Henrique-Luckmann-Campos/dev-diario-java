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


// ============================================================
// A CLASSE PRINCIPAL: o "prédio" onde o programa mora
// ============================================================
public class Main {

    // ----------------------------------------------------------
    // MÉTODO LISTAR: uma "receita" que mostra todas as tarefas.
    // Criamos uma vez e usamos em várias opções do menu,
    // assim não precisamos repetir o mesmo código.
    // ----------------------------------------------------------
    static void listar(ArrayList<Tarefa> tarefas) {

        // Passa por cada ficha do caderno, da primeira até a última
        for (int i = 0; i < tarefas.size(); i++) {

            // Pega a ficha que está na posição "i"
            Tarefa t = tarefas.get(i);

            // Se estiver concluída mostra [X], se não, mostra [ ]
            String status = t.concluida ? "[X]" : "[ ]";

            // Mostra na tela. O "i + 1" faz a contagem começar do 1,
            // porque o Java conta a partir do 0, mas as pessoas não.
            System.out.println((i + 1) + " - " + status + " " + t.descricao);
        }
    }

    // ----------------------------------------------------------
    // O MÉTODO MAIN: é aqui que o programa começa a rodar
    // ----------------------------------------------------------
    public static void main(String[] args) {

        // Liga o "ouvido" do programa: agora ele consegue ler o teclado
        Scanner scanner = new Scanner(System.in);

        // O "caderno" onde as fichas das tarefas ficam guardadas.
        // Começa vazio e vai crescendo conforme cadastramos.
        ArrayList<Tarefa> tarefas = new ArrayList<>();

        // Guarda a opção escolhida no menu.
        // Começa com -1 só para o programa conseguir entrar na repetição.
        int opcao = -1;

        // ------------------------------------------------------
        // REPETIÇÃO: o menu volta a aparecer até o usuário digitar 0
        // Lê-se: "ENQUANTO a opção for diferente de 0, continue"
        // ------------------------------------------------------
        while (opcao != 0) {

            // ---- Cabeçalho e menu que o usuário vê na tela ----
            System.out.println("-------------------------------");
            System.out.println("-----------DEV DIÁRIO----------");
            System.out.println("-------------------------------");
            System.out.println("1 - Cadastrar tarefa");
            System.out.println("2 - Listar tarefas");
            System.out.println("3 - Concluir tarefa");
            System.out.println("4 - Excluir tarefa");
            System.out.println("0 - Sair");
            System.out.println("-------------------------------");
            System.out.println("Escolha uma opcao:");

            // ---- Lê o número que o usuário digitou ----
            opcao = scanner.nextInt();

            // Limpa o "Enter" que sobrou da digitação.
            // Sem isso, a próxima leitura de texto seria pulada.
            scanner.nextLine();

            // ---- SWITCH: o "painel de botões" ----
            // Olha a opção escolhida e vai para o caso correspondente
            switch (opcao) {

                // ==============================================
                // OPÇÃO 1: CADASTRAR UMA TAREFA NOVA
                // ==============================================
                case 1: {
                    // Pede o texto da tarefa
                    System.out.println("Digite a tarefa:");

                    // Lê o que o usuário escreveu
                    String texto = scanner.nextLine();

                    // Cria uma ficha nova com esse texto e coloca no caderno
                    tarefas.add(new Tarefa(texto));

                    // Avisa que deu certo
                    System.out.println("Tarefa cadastrada com sucesso!");
                    break; // terminou: volta para o menu
                }

                // ==============================================
                // OPÇÃO 2: LISTAR TODAS AS TAREFAS
                // ==============================================
                case 2: {
                    // Se o caderno está vazio, avisa em vez de mostrar nada
                    if (tarefas.isEmpty()) {
                        System.out.println("Nenhuma tarefa cadastrada.");
                    } else {
                        // Se tem tarefas, usa a receita "listar" para mostrá-las
                        System.out.println("--- Suas tarefas ---");
                        listar(tarefas);
                    }
                    break; // volta para o menu
                }

                // ==============================================
                // OPÇÃO 3: CONCLUIR UMA TAREFA
                // ==============================================
                case 3: {
                    // Passo 1: não dá para concluir nada se não existe nada
                    if (tarefas.isEmpty()) {
                        System.out.println("Nenhuma tarefa para concluir.");
                        break; // sai e volta para o menu
                    }

                    // Passo 2: mostra as tarefas para o usuário escolher
                    System.out.println("--- Suas tarefas ---");
                    listar(tarefas);
                    System.out.println("Digite o numero da tarefa que deseja concluir:");

                    // Lê o número escolhido e limpa o Enter que sobrou
                    int numero = scanner.nextInt();
                    scanner.nextLine();

                    // Passo 3: confere se o número existe na lista.
                    // Se digitou 0, 99 ou negativo, avisa e volta ao menu.
                    if (numero < 1 || numero > tarefas.size()) {
                        System.out.println("Numero invalido!");
                        break;
                    }

                    // Passo 4: pega a ficha escolhida.
                    // O "- 1" converte a contagem da pessoa (começa no 1)
                    // para a contagem do Java (começa no 0).
                    Tarefa escolhida = tarefas.get(numero - 1);

                    // Passo 5: se já estava concluída, não há o que fazer
                    if (escolhida.concluida) {
                        System.out.println("Essa tarefa ja esta concluida.");
                        break;
                    }

                    // Passo 6: pergunta se o usuário tem certeza
                    System.out.println("Deseja concluir a tarefa \"" + escolhida.descricao + "\"?");
                    System.out.println("1 - Sim");
                    System.out.println("2 - Nao");

                    // Lê a resposta e limpa o Enter que sobrou
                    int confirmacao = scanner.nextInt();
                    scanner.nextLine();

                    // Passo 7: age conforme a resposta
                    if (confirmacao == 1) {
                        // Acende a "lâmpada": a tarefa agora está concluída
                        escolhida.concluida = true;
                        System.out.println("Tarefa concluida com sucesso!");
                    } else if (confirmacao == 2) {
                        // O usuário desistiu: não muda nada
                        System.out.println("Operacao cancelada.");
                    } else {
                        // Digitou qualquer outra coisa: cancela por segurança
                        System.out.println("Opcao invalida. Operacao cancelada.");
                    }
                    break; // volta para o menu
                }

                // ==============================================
                // OPÇÃO 4: EXCLUIR UMA TAREFA
                // ==============================================
                case 4: {
                    // Passo 1: não dá para excluir se o caderno está vazio
                    if (tarefas.isEmpty()) {
                        System.out.println("Nenhuma tarefa para excluir.");
                        break;
                    }

                    // Passo 2: mostra as tarefas para o usuário escolher
                    System.out.println("--- Suas tarefas ---");
                    listar(tarefas);
                    System.out.println("Digite o numero da tarefa que deseja excluir:");

                    // Lê o número escolhido e limpa o Enter que sobrou
                    int numero = scanner.nextInt();
                    scanner.nextLine();

                    // Passo 3: confere se o número existe na lista
                    if (numero < 1 || numero > tarefas.size()) {
                        System.out.println("Numero invalido!");
                        break;
                    }

                    // Passo 4: pega a ficha escolhida (lembrando do "- 1")
                    Tarefa escolhida = tarefas.get(numero - 1);

                    // Passo 5: pergunta se o usuário realmente quer apagar
                    System.out.println("Deseja realmente excluir a tarefa \"" + escolhida.descricao + "\"?");
                    System.out.println("1 - Sim");
                    System.out.println("2 - Nao");

                    // Lê a resposta e limpa o Enter que sobrou
                    int confirmacao = scanner.nextInt();
                    scanner.nextLine();

                    // Passo 6: age conforme a resposta
                    if (confirmacao == 1) {
                        // Tira a ficha do caderno. As de baixo sobem uma posição.
                        tarefas.remove(numero - 1);
                        System.out.println("Tarefa excluida com sucesso!");
                    } else if (confirmacao == 2) {
                        // O usuário desistiu: a tarefa continua no caderno
                        System.out.println("Operacao cancelada.");
                    } else {
                        // Resposta inesperada: cancela por segurança
                        System.out.println("Opcao invalida. Operacao cancelada.");
                    }
                    break; // volta para o menu
                }

                // ==============================================
                // OPÇÃO 0: SAIR DO PROGRAMA
                // ==============================================
                case 0:
                    // Só se despede. Como opcao agora vale 0, o "while"
                    // deixa de ser verdadeiro e o programa termina.
                    System.out.println("Saindo...");
                    break;

                // ==============================================
                // QUALQUER OUTRO NÚMERO: opção que não existe no menu
                // ==============================================
                default:
                    System.out.println("Opcao invalida!");
            }
        } // <- aqui termina a repetição (o while)

        // Desliga o "ouvido" do programa, pois já terminamos de usá-lo.
        // Só fazemos isso depois que o menu parou de se repetir.
        scanner.close();
    }
}