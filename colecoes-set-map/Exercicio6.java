import java.util.HashMap;
import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, String> produtos = new HashMap<>();
        int opcao;

        do {
            System.out.println("\n--- Controle de produtos ---");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Consultar produto pelo código");
            System.out.println("3 - Remover produto");
            System.out.println("4 - Alterar nome do produto");
            System.out.println("5 - Listar todos os produtos");
            System.out.println("6 - Verificar se um código está cadastrado");
            System.out.println("0 - Sair");
            opcao = lerInteiro(sc, "Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrar(produtos, sc);
                    break;
                case 2:
                    consultar(produtos, sc);
                    break;
                case 3:
                    remover(produtos, sc);
                    break;
                case 4:
                    alterar(produtos, sc);
                    break;
                case 5:
                    listar(produtos);
                    break;
                case 6:
                    verificar(produtos, sc);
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

    private static void cadastrar(HashMap<Integer, String> produtos, Scanner sc) {
        int codigo = lerInteiro(sc, "Código: ");
        if (produtos.containsKey(codigo)) {
            System.out.println("Já existe um produto com esse código.");
            return;
        }
        System.out.print("Nome do produto: ");
        String nome = sc.nextLine().trim();
        if (nome.isEmpty()) {
            System.out.println("Nome inválido.");
            return;
        }
        produtos.put(codigo, nome);
        System.out.println("Produto cadastrado.");
    }

    private static void consultar(HashMap<Integer, String> produtos, Scanner sc) {
        int codigo = lerInteiro(sc, "Código: ");
        String nome = produtos.get(codigo);
        if (nome == null) {
            System.out.println("Produto não encontrado.");
        } else {
            System.out.println("Produto " + codigo + ": " + nome);
        }
    }

    private static void remover(HashMap<Integer, String> produtos, Scanner sc) {
        int codigo = lerInteiro(sc, "Código: ");
        if (produtos.remove(codigo) == null) {
            System.out.println("Produto não encontrado.");
        } else {
            System.out.println("Produto removido.");
        }
    }

    private static void alterar(HashMap<Integer, String> produtos, Scanner sc) {
        int codigo = lerInteiro(sc, "Código: ");
        if (!produtos.containsKey(codigo)) {
            System.out.println("Produto não encontrado.");
            return;
        }
        System.out.print("Novo nome: ");
        String nome = sc.nextLine().trim();
        if (nome.isEmpty()) {
            System.out.println("Nome inválido.");
            return;
        }
        produtos.put(codigo, nome);
        System.out.println("Nome alterado.");
    }

    private static void listar(HashMap<Integer, String> produtos) {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        for (Integer codigo : produtos.keySet()) {
            System.out.println(codigo + " - " + produtos.get(codigo));
        }
    }

    private static void verificar(HashMap<Integer, String> produtos, Scanner sc) {
        int codigo = lerInteiro(sc, "Código: ");
        if (produtos.containsKey(codigo)) {
            System.out.println("O código " + codigo + " está cadastrado.");
        } else {
            System.out.println("O código " + codigo + " não está cadastrado.");
        }
    }
}
