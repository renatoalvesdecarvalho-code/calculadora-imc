/**
 * Classe SistemaIMC — Composição (parte 2) + Orquestração
 * Responsabilidade: processar o cálculo de IMC de uma Pessoa
 * e delegar o armazenamento ao objeto Historico.
 * SistemaIMC NÃO herda de Historico — ele o POSSUI (composição "tem-um").
 * Conceitos praticados: Composição, polimorfismo em ação,
 *                       delegação de responsabilidade,
 *                       encapsulamento, operadores, saída de dados.
 */
public class SistemaIMC {

    // Composição: SistemaIMC TEM-UM Historico
    private Historico historico = new Historico();

    /**
     * Processa o cálculo de IMC para qualquer objeto do tipo Pessoa.
     * Se for um Atleta, o polimorfismo aciona a classificação diferenciada
     * automaticamente — sem necessidade de if/instanceof.
     *
     * @param pessoa objeto Pessoa (ou subclasse) a ser processado
     */
    public void processar(Pessoa pessoa) {
        double imc    = pessoa.calcularIMC(pessoa.getPeso(), pessoa.getAltura());
        // POLIMORFISMO: se for Atleta, chama classificarIMC() do Atleta
        String classe = pessoa.classificarIMC(imc);

        String linha = String.format(
            "%s | IMC: %.2f (%s)", pessoa.getNome(), imc, classe
        );

        historico.adicionar(linha);
        System.out.println("\n" + pessoa.exibirPerfil());
        System.out.printf("IMC calculado: %.2f → %s%n%n", imc, classe);
    }

    /**
     * Delega a exibição do histórico ao objeto Historico interno.
     */
    public void exibirHistorico() {
        historico.exibir();
    }
}
