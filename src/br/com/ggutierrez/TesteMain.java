package br.com.ggutierrez;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TesteMain {

    private List<String> filtrarMulheres(List<String> pessoas) {
        return pessoas.stream()
                .filter(p -> p.split(",")[1].trim().equalsIgnoreCase("F"))
                .map(p -> p.split(",")[0].trim())
                .collect(Collectors.toList());
    }

    @Test
    void deveConterApenasNomesDeMulheres() {
        List<String> pessoas = Arrays.asList(
                "Carlos,M",
                "Ana,F",
                "Roberto,M",
                "Fernanda,F",
                "Lucas,M",
                "Julia,F"
        );

        List<String> mulheres = filtrarMulheres(pessoas);

        assertFalse(mulheres.isEmpty(), "A lista de mulheres não deve estar vazia");
        assertTrue(mulheres.containsAll(Arrays.asList("Ana", "Fernanda", "Julia")));
        assertFalse(mulheres.contains("Carlos"));
        assertFalse(mulheres.contains("Roberto"));
        assertFalse(mulheres.contains("Lucas"));
    }

    @Test
    void deveRetornarListaVaziaSeNaoHouverMulheres() {
        List<String> pessoas = Arrays.asList(
                "Carlos,M",
                "Roberto,M",
                "Lucas,M"
        );

        List<String> mulheres = filtrarMulheres(pessoas);

        assertTrue(mulheres.isEmpty(), "Deve retornar lista vazia quando não há mulheres");
    }

    @Test
    void deveIgnorarEspacosECaseDoGenero() {
        List<String> pessoas = Arrays.asList(
                "Ana, F",
                "Carlos, m",
                "Julia, f"
        );

        List<String> mulheres = filtrarMulheres(pessoas);

        assertEquals(2, mulheres.size(), "Deve conter exatamente 2 mulheres");
        assertTrue(mulheres.containsAll(Arrays.asList("Ana", "Julia")));
    }
}