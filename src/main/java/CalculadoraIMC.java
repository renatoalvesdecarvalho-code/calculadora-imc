/**
 * Interface CalculadoraIMC
 * Define o contrato que toda classe calculadora deve cumprir.
 * Conceito praticado: Interface (contrato sem implementação).
 */
public interface CalculadoraIMC {

    /**
     * Calcula e retorna o valor numérico do IMC.
     * @param peso   peso em quilogramas (double)
     * @param altura altura em metros (double)
     * @return valor calculado do IMC (double)
     */
    double calcularIMC(double peso, double altura);

    /**
     * Classifica o IMC e retorna a descrição textual.
     * @param imc valor numérico do IMC
     * @return classificação textual (String)
     */
    String classificarIMC(double imc);
}
