/**
 * EntradaInvalidaException — Exceção Personalizada
 * Herda de RuntimeException (exceção não verificada).
 * Lançada quando o usuário fornece dados inválidos:
 *   - valor não numérico para peso ou altura;
 *   - peso ou altura zero ou negativo;
 *   - opção inválida no menu.
 * Conceitos praticados: Herança (de Exception), tratamento de exceções,
 *                       exceção personalizada, robustez do código.
 */
public class EntradaInvalidaException extends RuntimeException {

    /**
     * Construtor que recebe a mensagem de erro
     * e a repassa para o construtor da superclasse via super().
     *
     * @param mensagem descrição clara e específica do erro
     */
    public EntradaInvalidaException(String mensagem) {
        super(mensagem);
    }
}
