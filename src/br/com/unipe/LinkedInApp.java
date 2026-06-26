package br.com.unipe;

import java.util.List;


public class LinkedInApp {
    public static void main(String[] args) {

        Grafo rede = new Grafo(false, true);


        rede.adicionaVertices(
                "Ana", "Bruno", "Carlos", "Daniela", "Eduardo", "Fernanda", // rede principal
                "Gabriel", "Hugo",     // grupo isolado 1
                "Igor", "Juliana");    // grupo isolado 2


        rede.addAresta("Ana", "Bruno", 1);
        rede.addAresta("Ana", "Carlos", 2);
        rede.addAresta("Ana", "Daniela", 8);
        rede.addAresta("Bruno", "Eduardo", 1);
        rede.addAresta("Carlos", "Eduardo", 1);
        rede.addAresta("Daniela", "Fernanda", 5);
        rede.addAresta("Eduardo", "Fernanda", 1);
        rede.addAresta("Gabriel", "Hugo", 1);
        rede.addAresta("Igor", "Juliana", 1);


        LinkedInAnalyzer analise = new LinkedInAnalyzer(rede);

        System.out.println("===== REDE SOCIAL PROFISSIONAL =====\n");


        System.out.println(">> Sugestões de conexão para Ana:");
        List<Sugestao> sugestoes = analise.sugereConexoes("Ana");
        if (sugestoes.isEmpty()) {
            System.out.println("   Nenhuma sugestão disponível.");
        } else {
            sugestoes.forEach(s -> System.out.println("   - " + s));
        }
        System.out.println();


        System.out.println(">> Grau de separação:");
        System.out.println("   Ana <-> Eduardo: " + analise.grauDeSeparacao("Ana", "Eduardo") + " passo(s)");
        System.out.println("   Ana <-> Fernanda: " + analise.grauDeSeparacao("Ana", "Fernanda") + " passo(s)");
        System.out.println("   Ana <-> Igor (isolados): " + analise.grauDeSeparacao("Ana", "Igor") + " passo(s)");
        System.out.println();


        System.out.println(">> Rota de maior afinidade (menor custo):");
        ResultadoCaminho rota = analise.rotaDeMaiorAfinidade("Ana", "Fernanda");
        System.out.println("   Ana -> Fernanda: " + rota);
        System.out.println("   (rota curta em passos seria Ana->Daniela->Fernanda, custo 13;");
        System.out.println("    Dijkstra acha Ana->Bruno->Eduardo->Fernanda, custo 3)");

        ResultadoCaminho rotaIsolada = analise.rotaDeMaiorAfinidade("Ana", "Juliana");
        System.out.println("   Ana -> Juliana (isolados): " + rotaIsolada);
        System.out.println();

        System.out.println(">> Sub-redes (componentes conexos):");
        List<List<String>> subRedes = analise.mapeiaGruposIsolados();
        for (int i = 0; i < subRedes.size(); i++) {
            System.out.println("   Sub-rede " + (i + 1) + ": " + subRedes.get(i));
        }
    }
}