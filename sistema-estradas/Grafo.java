import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class Grafo {
    private Map<String, List<Conexao>> cidades;

    public Grafo() {
        cidades = new LinkedHashMap<>();
    }

    private String buscarCidade(String nome) {
        for (String cidade : cidades.keySet()) {
            if (cidade.equalsIgnoreCase(nome)) {
                return cidade;
            }
        }
        return null;
    }

    private String exigirCidade(String nome) {
        String cidade = buscarCidade(nome.trim());
        if (cidade == null) {
            throw new IllegalArgumentException("Cidade \"" + nome.trim() + "\" não encontrada.");
        }
        return cidade;
    }

    private Conexao buscarConexao(String origem, String destino) {
        for (Conexao conexao : cidades.get(origem)) {
            if (conexao.getDestino().equals(destino)) {
                return conexao;
            }
        }
        return null;
    }

    public void cadastrarCidade(String nome) {
        nome = nome.trim();
        if (nome.isEmpty()) {
            throw new IllegalArgumentException("Nome de cidade inválido.");
        }
        if (buscarCidade(nome) != null) {
            throw new IllegalArgumentException("A cidade \"" + nome + "\" já está cadastrada.");
        }
        cidades.put(nome, new ArrayList<>());
    }

    public void cadastrarEstrada(String nomeOrigem, String nomeDestino, int distancia) {
        String origem = exigirCidade(nomeOrigem);
        String destino = exigirCidade(nomeDestino);
        if (origem.equals(destino)) {
            throw new IllegalArgumentException("Não é possível conectar uma cidade a ela mesma.");
        }
        if (distancia <= 0) {
            throw new IllegalArgumentException("A distância deve ser maior que zero.");
        }
        if (buscarConexao(origem, destino) != null) {
            throw new IllegalArgumentException("Já existe uma estrada entre " + origem + " e " + destino + ".");
        }
        cidades.get(origem).add(new Conexao(destino, distancia));
        cidades.get(destino).add(new Conexao(origem, distancia));
    }

    public void consultarConexoes(String nome) {
        String cidade = exigirCidade(nome);
        List<Conexao> conexoes = cidades.get(cidade);
        if (conexoes.isEmpty()) {
            System.out.println(cidade + " não possui estradas.");
            return;
        }
        System.out.println("Cidades conectadas a " + cidade + ":");
        for (Conexao conexao : conexoes) {
            System.out.println("- " + conexao.getDestino() + " (" + conexao.getDistancia() + " km)");
        }
    }

    public int consultarGrau(String nome) {
        String cidade = exigirCidade(nome);
        return cidades.get(cidade).size();
    }

    public void exibirGrafo() {
        if (cidades.isEmpty()) {
            System.out.println("Nenhuma cidade cadastrada.");
            return;
        }
        for (String cidade : cidades.keySet()) {
            System.out.println(cidade + ":");
            List<Conexao> conexoes = cidades.get(cidade);
            if (conexoes.isEmpty()) {
                System.out.println("  (sem estradas)");
            }
            for (Conexao conexao : conexoes) {
                System.out.println("  -> " + conexao.getDestino() + " (" + conexao.getDistancia() + " km)");
            }
        }
    }

    public void encontrarMenorCaminho(String nomeOrigem, String nomeDestino) {
        String origem = exigirCidade(nomeOrigem);
        String destino = exigirCidade(nomeDestino);

        Map<String, Integer> distancias = new HashMap<>();
        Map<String, String> anterior = new HashMap<>();
        Set<String> visitadas = new HashSet<>();
        for (String cidade : cidades.keySet()) {
            distancias.put(cidade, Integer.MAX_VALUE);
        }
        distancias.put(origem, 0);

        PriorityQueue<Map.Entry<String, Integer>> fila =
                new PriorityQueue<>((a, b) -> Integer.compare(a.getValue(), b.getValue()));
        fila.add(new AbstractMap.SimpleEntry<>(origem, 0));

        while (!fila.isEmpty()) {
            String atual = fila.poll().getKey();
            if (visitadas.contains(atual)) {
                continue;
            }
            visitadas.add(atual);
            if (atual.equals(destino)) {
                break;
            }
            for (Conexao conexao : cidades.get(atual)) {
                String vizinha = conexao.getDestino();
                int novaDistancia = distancias.get(atual) + conexao.getDistancia();
                if (novaDistancia < distancias.get(vizinha)) {
                    distancias.put(vizinha, novaDistancia);
                    anterior.put(vizinha, atual);
                    fila.add(new AbstractMap.SimpleEntry<>(vizinha, novaDistancia));
                }
            }
        }

        if (distancias.get(destino) == Integer.MAX_VALUE) {
            System.out.println("Não existe caminho entre " + origem + " e " + destino + ".");
            return;
        }

        List<String> caminho = new ArrayList<>();
        String cidade = destino;
        while (cidade != null) {
            caminho.add(cidade);
            cidade = anterior.get(cidade);
        }
        Collections.reverse(caminho);

        System.out.println("Menor caminho: " + String.join(" -> ", caminho));
        System.out.println("Distância total: " + distancias.get(destino) + " km");
    }
}
