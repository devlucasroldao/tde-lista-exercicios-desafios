import java.util.HashMap;
import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, String> agenda = new HashMap<>();
        int opcao;

        do {
            System.out.println("\n--- Agenda de contatos ---");
            System.out.println("1 - Cadastrar contato");
            System.out.println("2 - Consultar telefone");
            System.out.println("3 - Atualizar telefone");
            System.out.println("4 - Remover contato");
            System.out.println("5 - Exibir todos os contatos");
            System.out.println("6 - Quantidade de contatos");
            System.out.println("0 - Sair");
            opcao = lerInteiro(sc, "Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrar(agenda, sc);
                    break;
                case 2:
                    consultar(agenda, sc);
                    break;
                case 3:
                    atualizar(agenda, sc);
                    break;
                case 4:
                    remover(agenda, sc);
                    break;
                case 5:
                    exibir(agenda);
                    break;
                case 6:
                    System.out.println("Contatos na agenda: " + agenda.size());
                    break;
                case 0:
                    System.out.println("Encerrando.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static int lerInteiro(Scanner sc, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    private static void cadastrar(HashMap<String, String> agenda, Scanner sc) {
        System.out.print("Nome: ");
        String nome = sc.nextLine().trim();
        if (nome.isEmpty()) {
            System.out.println("Nome inválido.");
            return;
        }
        if (agenda.containsKey(nome)) {
            System.out.println("Esse contato já existe. Use a opção de atualizar.");
            return;
        }
        System.out.print("Telefone: ");
        String telefone = sc.nextLine().trim();
        agenda.put(nome, telefone);
        System.out.println("Contato cadastrado.");
    }

    private static void consultar(HashMap<String, String> agenda, Scanner sc) {
        System.out.print("Nome: ");
        String nome = sc.nextLine().trim();
        String telefone = agenda.get(nome);
        if (telefone == null) {
            System.out.println("Contato não encontrado.");
        } else {
            System.out.println("Telefone de " + nome + ": " + telefone);
        }
    }

    private static void atualizar(HashMap<String, String> agenda, Scanner sc) {
        System.out.print("Nome: ");
        String nome = sc.nextLine().trim();
        if (!agenda.containsKey(nome)) {
            System.out.println("Contato não encontrado.");
            return;
        }
        System.out.print("Novo telefone: ");
        String telefone = sc.nextLine().trim();
        agenda.put(nome, telefone);
        System.out.println("Telefone atualizado.");
    }

    private static void remover(HashMap<String, String> agenda, Scanner sc) {
        System.out.print("Nome: ");
        String nome = sc.nextLine().trim();
        if (agenda.remove(nome) == null) {
            System.out.println("Contato não encontrado.");
        } else {
            System.out.println("Contato removido.");
        }
    }

    private static void exibir(HashMap<String, String> agenda) {
        if (agenda.isEmpty()) {
            System.out.println("A agenda está vazia.");
            return;
        }
        for (String nome : agenda.keySet()) {
            System.out.println(nome + " - " + agenda.get(nome));
        }
    }
}
