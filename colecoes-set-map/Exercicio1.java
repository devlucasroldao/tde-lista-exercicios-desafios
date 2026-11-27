import java.util.HashSet;
import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<String> alunos = new HashSet<>();

        System.out.println("Cadastro de 5 alunos");
        while (alunos.size() < 5) {
            System.out.print("Nome do aluno " + (alunos.size() + 1) + ": ");
            String nome = sc.nextLine().trim();
            if (nome.isEmpty()) {
                System.out.println("Nome inválido.");
            } else if (alunos.add(nome)) {
                System.out.println("Aluno cadastrado.");
            } else {
                System.out.println("Esse aluno já estava cadastrado.");
            }
        }

        System.out.println("\nAlunos cadastrados:");
        for (String aluno : alunos) {
            System.out.println(aluno);
        }

        System.out.print("\nDigite o nome do aluno que deseja procurar: ");
        String busca = sc.nextLine().trim();
        if (alunos.contains(busca)) {
            System.out.println(busca + " está matriculado.");
        } else {
            System.out.println(busca + " não está matriculado.");
        }

        System.out.print("\nDigite o nome do aluno que deseja remover: ");
        String remover = sc.nextLine().trim();
        if (alunos.remove(remover)) {
            System.out.println(remover + " foi removido.");
        } else {
            System.out.println(remover + " não está cadastrado.");
        }

        System.out.println("\nTotal de alunos cadastrados: " + alunos.size());
    }
}
