package br.com.unipe;

import java.util.*;

public class LinkedInAnalyzer {

    private final Grafo rede;


    public LinkedInAnalyzer(Grafo rede) {
        this.rede = rede;
    }

    public List<Sugestao> sugereConexoes(String nomePessoa) {
        Vertice pessoa = rede.encontraVertice(nomePessoa).orElseThrow(
                () -> new IllegalArgumentException("Vertice " + nomePessoa + " não encontrado."));


        List<Vertice> amigosDiretos = pessoa.getAdjacencias();


        Map<Vertice, Integer> amigosEmComum = new HashMap<>();


        for (Vertice amigo : amigosDiretos) {
            for (Vertice candidato : amigo.getAdjacencias()) {

                if (candidato.equals(pessoa)) {
                    continue;
                }

                if (amigosDiretos.contains(candidato)) {
                    continue;
                }

                amigosEmComum.merge(candidato, 1, Integer::sum);
            }
        }

        List<Sugestao> sugestoes = new ArrayList<>();
        for (Map.Entry<Vertice, Integer> entrada : amigosEmComum.entrySet()) {
            sugestoes.add(new Sugestao(entrada.getKey().getNome(), entrada.getValue()));
        }

        sugestoes.sort(Comparator.comparingInt(Sugestao::getAmigosEmComum).reversed()
                .thenComparing(Sugestao::getNome));

        return sugestoes;
    }

    public int grauDeSeparacao(String origem, String destino) {
        return rede.grauDeSeparacao(origem, destino);
    }

    public ResultadoCaminho rotaDeMaiorAfinidade(String origem, String destino) {
        return rede.dijkstra(origem, destino);
    }

    public List<List<String>> mapeiaGruposIsolados() {
        List<List<String>> subRedes = new ArrayList<>();
        Set<Vertice> visitadosGlobal = new HashSet<>();

        for (Vertice inicio : rede.getVertices()) {

            if (visitadosGlobal.contains(inicio)) {
                continue;
            }


            List<String> grupo = new ArrayList<>();
            Queue<Vertice> fila = new LinkedList<>();
            fila.add(inicio);
            visitadosGlobal.add(inicio);

            while (!fila.isEmpty()) {
                Vertice atual = fila.poll();
                grupo.add(atual.getNome());

                for (Vertice vizinho : atual.getAdjacencias()) {
                    if (!visitadosGlobal.contains(vizinho)) {
                        visitadosGlobal.add(vizinho);
                        fila.add(vizinho);
                    }
                }
            }

            Collections.sort(grupo);
            subRedes.add(grupo);
        }

        return subRedes;
    }
}