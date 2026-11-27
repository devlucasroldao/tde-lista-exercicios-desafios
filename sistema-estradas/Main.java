import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Grafo grafo = new Grafo();
        carregarDadosIniciais(grafo);
        int opcao;

        do {
            System.out.println("\n========== SISTEMA DE ESTRADAS ==========");
            System.out.println("1 - Cadastrar cidade");
            System.out.println("2 - Cadastrar estrada");
            System.out.println("3 - Consultar conexões de uma cidade");
            System.out.println("4 - Consultar grau de uma cidade");
            System.out.println("5 - Exibir grafo completo");
            System.out.println("6 - Encontrar menor caminho entre cidades");
            System.out.println("0 - Sair");
            opcao = lerInteiro(sc, "Escolha uma opção: ");

            try {
                switch (opcao) {
                    case 1:
                        System.out.print("Nome da cidade: ");
                        grafo.cadastrarCidade(sc.nextLine());
                        System.out.println("Cidade cadastrada com sucesso.");
                        break;
                    case 2:
                        System.out.print("Cidade de origem: ");
                        String origem = sc.nextLine();
                        System.out.print("Cidade de destino: ");
                        String destino = sc.nextLine();
                        int distancia = lerInteiro(sc, "Distância (km): ");
                        grafo.cadastrarEstrada(origem, destino, distancia);
                        System.out.println("Estrada cadastrada com sucesso.");
                        break;
                    case 3:
                        System.out.print("Nome da cidade: ");
                        grafo.consultarConexoes(sc.nextLine());
                        break;
                    case 4:
                        System.out.print("Nome da cidade: ");
                        String nome = sc.nextLine();
                        System.out.println("Grau de " + nome.trim() + ": " + grafo.consultarGrau(nome));
                        break;
                    case 5:
                        grafo.exibirGrafo();
                        break;
                    case 6:
                        System.out.print("Cidade de origem: ");
                        String inicio = sc.nextLine();
                        System.out.print("Cidade de destino: ");
                        String fim = sc.nextLine();
                        grafo.encontrarMenorCaminho(inicio, fim);
                        break;
                    case 0:
                        System.out.println("Encerrando o sistema.");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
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

    private static void carregarDadosIniciais(Grafo grafo) {
        String[] cidades = {"Torres", "Osório", "Araranguá", "Capão da Canoa",
                "Porto Alegre", "Tramandaí", "Criciúma", "Florianópolis"};
        for (String cidade : cidades) {
            grafo.cadastrarCidade(cidade);
        }

        grafo.cadastrarEstrada("Torres", "Osório", 90);
        grafo.cadastrarEstrada("Torres", "Araranguá", 75);
        grafo.cadastrarEstrada("Osório", "Capão da Canoa", 35);
        grafo.cadastrarEstrada("Osório", "Porto Alegre", 100);
        grafo.cadastrarEstrada("Capão da Canoa", "Tramandaí", 25);
        grafo.cadastrarEstrada("Tramandaí", "Porto Alegre", 120);
        grafo.cadastrarEstrada("Araranguá", "Criciúma", 35);
        grafo.cadastrarEstrada("Criciúma", "Florianópolis", 200);
        grafo.cadastrarEstrada("Porto Alegre", "Florianópolis", 460);
    }
}
