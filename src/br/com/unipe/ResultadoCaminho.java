package br.com.unipe;

import lombok.Getter;

import java.util.List;

@Getter
public class ResultadoCaminho {
    private final List<String> caminho;

    private final int custo;

    public ResultadoCaminho(List<String> caminho, int custo) {
        this.caminho = caminho;
        this.custo = custo;
    }

    @Override
    public String toString() {
        if (caminho.isEmpty()) {
            return "Caminho inalcançável (custo = -1)";
        }
        return "Caminho: " + String.join(" -> ", caminho) + " | Custo: " + custo;
    }
}
