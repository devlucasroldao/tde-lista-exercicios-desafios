import java.util.HashMap;
import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Integer> ranking = new HashMap<>();
        int opcao;

        do {
            System.out.println("\n--- Ranking de jogadores ---");
            System.out.println("1 - Cadastrar jogador");
            System.out.println("2 - Atualizar pontuação");
            System.out.println("3 - Consultar pontuação");
            System.out.println("4 - Exibir todos os jogadores");
            System.out.println("5 - Jogador com a maior pontuação");
            System.out.println("6 - Média de pontuação");
            System.out.println("0 - Sair");
            opcao = lerInteiro(sc, "Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrar(ranking, sc);
                    break;
                case 2:
                    atualizar(ranking, sc);
                    break;
                case 3:
                    consultar(ranking, sc);
                    break;
                case 4:
                    exibir(ranking);
                    break;
                case 5:
                    maiorPontuacao(ranking);
                    break;
                case 6:
                    media(ranking);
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

    private static void cadastrar(HashMap<String, Integer> ranking, Scanner sc) {
        System.out.print("Nome do jogador: ");
        String nome = sc.nextLine().trim();
        if (nome.isEmpty()) {
            System.out.println("Nome inválido.");
            return;
        }
        if (ranking.containsKey(nome)) {
            System.out.println("Esse jogador já está cadastrado. Use a opção de atualizar.");
            return;
        }
        int pontos = lerInteiro(sc, "Pontuação: ");
        ranking.put(nome, pontos);
        System.out.println("Jogador cadastrado.");
    }

    private static void atualizar(HashMap<String, Integer> ranking, Scanner sc) {
        System.out.print("Nome do jogador: ");
        String nome = sc.nextLine().trim();
        if (!ranking.containsKey(nome)) {
            System.out.println("Jogador não encontrado.");
            return;
        }
        int pontos = lerInteiro(sc, "Nova pontuação: ");
        ranking.put(nome, pontos);
        System.out.println("Pontuação atualizada.");
    }

    private static void consultar(HashMap<String, Integer> ranking, Scanner sc) {
        System.out.print("Nome do jogador: ");
        String nome = sc.nextLine().trim();
        Integer pontos = ranking.get(nome);
        if (pontos == null) {
            System.out.println("Jogador não encontrado.");
        } else {
            System.out.println(nome + ": " + pontos + " pontos");
        }
    }

    private static void exibir(HashMap<String, Integer> ranking) {
        if (ranking.isEmpty()) {
            System.out.println("Nenhum jogador cadastrado.");
            return;
        }
        for (String nome : ranking.keySet()) {
            System.out.println(nome + ": " + ranking.get(nome) + " pontos");
        }
    }

    private static void maiorPontuacao(HashMap<String, Integer> ranking) {
        if (ranking.isEmpty()) {
            System.out.println("Nenhum jogador cadastrado.");
            return;
        }
        int maior = Integer.MIN_VALUE;
        for (int pontos : ranking.values()) {
            if (pontos > maior) {
                maior = pontos;
            }
        }
        for (String nome : ranking.keySet()) {
            if (ranking.get(nome) == maior) {
                System.out.println("Maior pontuação: " + nome + " com " + maior + " pontos");
            }
        }
    }

    private static void media(HashMap<String, Integer> ranking) {
        if (ranking.isEmpty()) {
            System.out.println("Nenhum jogador cadastrado.");
            return;
        }
        long soma = 0;
        for (int pontos : ranking.values()) {
            soma += pontos;
        }
        double media = (double) soma / ranking.size();
        System.out.printf("Média de pontuação: %.2f%n", media);
    }
}
