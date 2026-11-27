import java.util.HashMap;
import java.util.Scanner;

public class Exercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Integer> frequencias = new HashMap<>();

        System.out.print("Digite um texto: ");
        String texto = sc.nextLine().trim();

        if (texto.isEmpty()) {
            System.out.println("Nenhum texto foi digitado.");
            return;
        }

        String[] palavras = texto.split("\\s+");
        for (String palavra : palavras) {
            if (frequencias.containsKey(palavra)) {
                frequencias.put(palavra, frequencias.get(palavra) + 1);
            } else {
                frequencias.put(palavra, 1);
            }
        }

        System.out.println("\nPalavra | Frequência");
        for (String palavra : frequencias.keySet()) {
            System.out.println(palavra + " | " + frequencias.get(palavra));
        }

        int maior = 0;
        for (int quantidade : frequencias.values()) {
            if (quantidade > maior) {
                maior = quantidade;
            }
        }

        System.out.println("\nPalavra mais frequente (" + maior + " ocorrências):");
        for (String palavra : frequencias.keySet()) {
            if (frequencias.get(palavra) == maior) {
                System.out.println(palavra);
            }
        }
    }
}
