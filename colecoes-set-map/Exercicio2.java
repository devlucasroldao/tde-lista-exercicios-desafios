import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<String> palavras = new LinkedHashSet<>();

        System.out.print("Digite uma frase: ");
        String frase = sc.nextLine().trim();

        if (!frase.isEmpty()) {
            String[] partes = frase.split("\\s+");
            for (String palavra : partes) {
                palavras.add(palavra);
            }
        }

        System.out.println("\nPalavras únicas:");
        for (String palavra : palavras) {
            System.out.println(palavra);
        }

        System.out.println("\nTotal de palavras diferentes: " + palavras.size());
    }
}
