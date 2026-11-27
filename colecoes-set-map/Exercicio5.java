import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Set<String>> eventos = new LinkedHashMap<>();
        int opcao;

        do {
            System.out.println("\n--- Eventos acadêmicos ---");
            System.out.println("1 - Cadastrar evento");
            System.out.println("2 - Inscrever participante");
            System.out.println("3 - Exibir participantes de um evento");
            System.out.println("4 - Em quantos eventos um participante está inscrito");
            System.out.println("5 - Quantidade de participantes de cada evento");
            System.out.println("0 - Sair");
            opcao = lerInteiro(sc, "Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrarEvento(eventos, sc);
                    break;
                case 2:
                    inscrever(eventos, sc);
                    break;
                case 3:
                    exibirParticipantes(eventos, sc);
                    break;
                case 4:
                    contarEventosDoParticipante(eventos, sc);
                    break;
                case 5:
                    exibirQuantidades(eventos);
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

    private static void cadastrarEvento(Map<String, Set<String>> eventos, Scanner sc) {
        System.out.print("Nome do evento: ");
        String evento = sc.nextLine().trim();
        if (evento.isEmpty()) {
            System.out.println("Nome inválido.");
        } else if (eventos.containsKey(evento)) {
            System.out.println("Esse evento já está cadastrado.");
        } else {
            eventos.put(evento, new LinkedHashSet<>());
            System.out.println("Evento cadastrado.");
        }
    }

    private static void inscrever(Map<String, Set<String>> eventos, Scanner sc) {
        System.out.print("Nome do evento: ");
        String evento = sc.nextLine().trim();
        Set<String> participantes = eventos.get(evento);
        if (participantes == null) {
            System.out.println("Evento não encontrado.");
            return;
        }
        System.out.print("Nome do participante: ");
        String participante = sc.nextLine().trim();
        if (participante.isEmpty()) {
            System.out.println("Nome inválido.");
        } else if (participantes.add(participante)) {
            System.out.println("Participante inscrito.");
        } else {
            System.out.println("Esse participante já está inscrito neste evento.");
        }
    }

    private static void exibirParticipantes(Map<String, Set<String>> eventos, Scanner sc) {
        System.out.print("Nome do evento: ");
        String evento = sc.nextLine().trim();
        Set<String> participantes = eventos.get(evento);
        if (participantes == null) {
            System.out.println("Evento não encontrado.");
            return;
        }
        System.out.println("Evento: " + evento);
        if (participantes.isEmpty()) {
            System.out.println("Nenhum participante inscrito.");
        } else {
            System.out.println("Participantes: " + String.join(", ", participantes));
        }
    }

    private static void contarEventosDoParticipante(Map<String, Set<String>> eventos, Scanner sc) {
        System.out.print("Nome do participante: ");
        String participante = sc.nextLine().trim();
        int total = 0;
        for (Set<String> participantes : eventos.values()) {
            if (participantes.contains(participante)) {
                total++;
            }
        }
        System.out.println(participante + " está inscrito em " + total + " evento(s).");
    }

    private static void exibirQuantidades(Map<String, Set<String>> eventos) {
        if (eventos.isEmpty()) {
            System.out.println("Nenhum evento cadastrado.");
            return;
        }
        for (String evento : eventos.keySet()) {
            System.out.println(evento + ": " + eventos.get(evento).size() + " participante(s)");
        }
    }
}
