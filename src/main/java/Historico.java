import java.util.ArrayList;
import java.util.List;

/**
 * Classe Historico — Composição (parte 1)
 * Responsabilidade única: armazenar e exibir os registros de cálculo de IMC.
 * Esta classe NÃO herda de nenhuma outra e NÃO implementa nenhuma interface.
 * Ela é um componente simples e isolado, usado por composição no SistemaIMC.
 * Conceitos praticados: Composição (será usada como atributo),
 *                       encapsulamento, loop for-each,
 *                       condicionais, entrada e saída.
 */
public class Historico {

    // Atributo privado — lista de registros em texto
    private List<String> registros = new ArrayList<>();

    /**
     * Adiciona um novo registro à lista.
     * Chamado toda vez que um IMC for calculado com sucesso.
     */
    public void adicionar(String registro) {
        registros.add(registro);
    }

    /**
     * Exibe todos os registros no console.
     * Se a lista estiver vazia, informa o usuário.
     * Usa loop for-each para percorrer os registros.
     */
    public void exibir() {
        if (registros.isEmpty()) {
            System.out.println("Nenhum cálculo registrado.");
            return;
        }
        System.out.println("\n=== Histórico de Cálculos ===");
        for (String r : registros) {
            System.out.println("  → " + r);
        }
        System.out.println("=============================\n");
    }

    /** Retorna o número total de registros. */
    public int total() {
        return registros.size();
    }
}
