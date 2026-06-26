import java.util.Scanner;

/**
 * Main.java — Ponto de Entrada e Menu CLI Interativo
 * Integra todos os conceitos do projeto:
 *   - Entrada/saída, tipos, variáveis, operadores
 *   - Condicionais, loops (do-while)
 *   - Instanciação de objetos (Pessoa e Atleta)
 *   - Polimorfismo de referência
 *   - Recursão (demonstrada no cadastro)
 *   - Tratamento de exceções (try/catch em todos os pontos de leitura)
 * Conceitos praticados: Todos — ponto de integração do sistema.
 */
public class Main {

    // ── Auxiliares de leitura com tratamento de exceção ────────────────────

    /**
     * Lê um double do Scanner com validação e exceção personalizada.
     */
    static double lerDouble(Scanner sc, String campo) {
        try {
            double valor = sc.nextDouble();
            if (valor <= 0) {
                throw new EntradaInvalidaException(
                    campo + " deve ser positivo!"
                );
            }
            return valor;
        } catch (java.util.InputMismatchException e) {
            sc.nextLine(); // limpa buffer
            throw new EntradaInvalidaException(
                "Digite apenas números para " + campo + "!"
            );
        }
    }

    /**
     * Lê um int do Scanner com validação e exceção personalizada.
     */
    static int lerInt(Scanner sc, String campo) {
        try {
            int valor = sc.nextInt();
            if (valor <= 0) {
                throw new EntradaInvalidaException(
                    campo + " deve ser positivo!"
                );
            }
            return valor;
        } catch (java.util.InputMismatchException e) {
            sc.nextLine();
            throw new EntradaInvalidaException(
                "Digite apenas números inteiros para " + campo + "!"
            );
        }
    }

    // ── Método principal ───────────────────────────────────────────────────

    public static void main(String[] args) {

        Scanner   sc      = new Scanner(System.in);
        SistemaIMC sistema = new SistemaIMC();

        // Variável de referência polimórfica — pode apontar para Pessoa ou Atleta
        Pessoa ultimaCadastrada = null;

        // Tipos de dados: int (opção), boolean (controle do loop)
        int     opcao  = -1;
        boolean rodando = true;

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   Calculadora de IMC — Estúdio POO   ║");
        System.out.println("╚══════════════════════════════════════╝");

        // Loop do-while: mantém o menu ativo até o usuário escolher sair
        do {
            System.out.println("\n┌─ MENU ──────────────────────────────┐");
            System.out.println("│ 1. Cadastrar Pessoa                  │");
            System.out.println("│ 2. Cadastrar Atleta                  │");
            System.out.println("│ 3. Calcular e exibir IMC             │");
            System.out.println("│ 4. Exibir histórico de cálculos      │");
            System.out.println("│ 0. Encerrar                          │");
            System.out.println("└──────────────────────────────────────┘");
            System.out.print("Opção: ");

            try {
                opcao = lerInt(sc, "opção");
                sc.nextLine(); // limpa quebra de linha

                // Condicional if/else if para direcionar cada opção
                if (opcao == 1) {

                    // ── Cadastrar Pessoa ───────────────────────────────────
                    System.out.print("Nome: ");
                    String nome = sc.nextLine().trim();

                    System.out.print("Idade: ");
                    int idade = lerInt(sc, "idade");
                    sc.nextLine();

                    System.out.print("Peso (kg): ");
                    double peso = lerDouble(sc, "peso");
                    sc.nextLine();

                    System.out.print("Altura (m): ");
                    double altura = lerDouble(sc, "altura");
                    sc.nextLine();

                    // Demonstração da recursão no cadastro
                    double imcRecursivo = CalculadoraRecursiva.calcularIMCRecursivo(peso, altura);
                    System.out.printf(
                        "[Recursão] potencia(%.2f, 2) = %.4f%n", altura,
                        CalculadoraRecursiva.potencia(altura, 2)
                    );

                    ultimaCadastrada = new Pessoa(nome, idade, peso, altura);
                    System.out.println("✔ Pessoa cadastrada com sucesso!");

                } else if (opcao == 2) {

                    // ── Cadastrar Atleta ───────────────────────────────────
                    System.out.print("Nome: ");
                    String nome = sc.nextLine().trim();

                    System.out.print("Idade: ");
                    int idade = lerInt(sc, "idade");
                    sc.nextLine();

                    System.out.print("Peso (kg): ");
                    double peso = lerDouble(sc, "peso");
                    sc.nextLine();

                    System.out.print("Altura (m): ");
                    double altura = lerDouble(sc, "altura");
                    sc.nextLine();

                    System.out.print("Modalidade esportiva: ");
                    String modalidade = sc.nextLine().trim();

                    ultimaCadastrada = new Atleta(nome, idade, peso, altura, modalidade);
                    System.out.println("✔ Atleta cadastrado com sucesso!");

                } else if (opcao == 3) {

                    // ── Calcular e exibir IMC ──────────────────────────────
                    if (ultimaCadastrada == null) {
                        System.out.println("⚠ Nenhuma pessoa cadastrada ainda!");
                    } else {
                        // POLIMORFISMO: sistema.processar() chama o método
                        // correto dependendo do tipo real do objeto em runtime
                        sistema.processar(ultimaCadastrada);
                    }

                } else if (opcao == 4) {

                    // ── Histórico ──────────────────────────────────────────
                    sistema.exibirHistorico();

                } else if (opcao == 0) {

                    rodando = false;
                    System.out.println("\nSistema encerrado. Até logo!");

                } else {
                    throw new EntradaInvalidaException(
                        "Opção inválida! Digite um número entre 0 e 4."
                    );
                }

            } catch (EntradaInvalidaException e) {
                // Captura exceção personalizada — exibe mensagem e continua
                System.out.println("✘ Erro: " + e.getMessage());
                sc.nextLine(); // garante limpeza do buffer em qualquer situação
            }

        } while (rodando);

        sc.close();
    }
}
