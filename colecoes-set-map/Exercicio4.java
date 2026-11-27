import java.util.HashMap;
import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, String> dicionario = new HashMap<>();
        dicionario.put("casa", "house");
        dicionario.put("carro", "car");
        dicionario.put("cachorro", "dog");
        dicionario.put("livro", "book");
        dicionario.put("computador", "computer");
        int opcao;

        do {
            System.out.println("\n--- Dicionário Português-Inglês ---");
            System.out.println("1 - Cadastrar palavra");
            System.out.println("2 - Consultar tradução");
            System.out.println("3 - Exibir todas as palavras");
            System.out.println("4 - Remover palavra");
            System.out.println("5 - Quantidade de palavras");
            System.out.println("0 - Sair");
            opcao = lerInteiro(sc, "Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrar(dicionario, sc);
                    break;
                case 2:
                    consultar(dicionario, sc);
                    break;
                case 3:
                    exibir(dicionario);
                    break;
                case 4:
                    remover(dicionario, sc);
                    break;
                case 5:
                    System.out.println("Palavras cadastradas: " + dicionario.size());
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

    private static void cadastrar(HashMap<String, String> dicionario, Scanner sc) {
        System.out.print("Palavra em português: ");
        String portugues = sc.nextLine().trim().toLowerCase();
        System.out.print("Tradução em inglês: ");
        String ingles = sc.nextLine().trim().toLowerCase();
        if (portugues.isEmpty() || ingles.isEmpty()) {
            System.out.println("Palavra inválida.");
            return;
        }
        dicionario.put(portugues, ingles);
        System.out.println("Palavra cadastrada.");
    }

    private static void consultar(HashMap<String, String> dicionario, Scanner sc) {
        System.out.print("Palavra em português: ");
        String portugues = sc.nextLine().trim().toLowerCase();
        String ingles = dicionario.get(portugues);
        if (ingles == null) {
            System.out.println("Palavra não encontrada.");
        } else {
            System.out.println(portugues + " = " + ingles);
        }
    }

    private static void exibir(HashMap<String, String> dicionario) {
        if (dicionario.isEmpty()) {
            System.out.println("O dicionário está vazio.");
            return;
        }
        for (String portugues : dicionario.keySet()) {
            System.out.println(portugues + " = " + dicionario.get(portugues));
        }
    }

    private static void remover(HashMap<String, String> dicionario, Scanner sc) {
        System.out.print("Palavra em português: ");
        String portugues = sc.nextLine().trim().toLowerCase();
        if (dicionario.remove(portugues) == null) {
            System.out.println("Palavra não encontrada.");
        } else {
            System.out.println("Palavra removida.");
        }
    }
}
