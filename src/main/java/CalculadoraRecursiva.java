/**
 * Classe CalculadoraRecursiva — Funções e Recursão
 * Responsabilidade única: fornecer cálculos auxiliares reutilizáveis.
 * A recursão é usada para calcular a potência (base^exp)
 * sem utilizar Math.pow() — demonstrando recursão na prática.
 * Conceitos praticados: Funções com responsabilidade única,
 *                       recursão (caso-base + passo recursivo),
 *                       operadores aritméticos, tipos de dados.
 */
public class CalculadoraRecursiva {

    /**
     * Calcula base elevado ao expoente (int) de forma RECURSIVA.
     * - Caso-base:  se exp == 0, retorna 1 (qualquer número^0 = 1).
     * - Passo rec.: base * potencia(base, exp - 1).
     *
     * @param base valor da base (double)
     * @param exp  expoente inteiro não-negativo
     * @return resultado de base^exp (double)
     */
    public static double potencia(double base, int exp) {
        if (exp == 0) return 1;                    // caso-base
        return base * potencia(base, exp - 1);     // chamada recursiva
    }

    /**
     * Calcula o IMC usando a função recursiva de potência.
     * Uso: imc = peso / potencia(altura, 2)
     *
     * @param peso   peso em kg
     * @param altura altura em metros
     * @return IMC calculado com potência recursiva
     */
    public static double calcularIMCRecursivo(double peso, double altura) {
        return peso / potencia(altura, 2);
    }

    /**
     * Método adicional (não recursivo) que demonstra o uso de funções simples:
     * arredonda o IMC para N casas decimais e retorna uma linha formatada.
     *
     * @param imc    valor do IMC
     * @param casas  número de casas decimais
     * @return String com IMC arredondado
     */
    public static String formatarIMC(double imc, int casas) {
        String formato = "%." + casas + "f";
        return String.format(formato, imc);
    }
}
