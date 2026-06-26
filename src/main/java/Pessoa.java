/**
 * Classe Pessoa — Herança + Encapsulamento + Interface
 * Estende PessoaBase e implementa CalculadoraIMC.
 * Conceitos praticados: Herança, encapsulamento (private + getters/setters
 *                       com validação), implementação de interface,
 *                       tipos de dados, operadores, condicionais.
 */
public class Pessoa extends PessoaBase implements CalculadoraIMC {

    // Atributos PRIVADOS — encapsulamento
    private double  peso;
    private double  altura;
    private boolean ativo;

    /**
     * Construtor que recebe nome, idade, peso e altura.
     * Usa super() para delegar nome e idade à superclasse.
     * O atributo 'ativo' é inicializado como true por padrão.
     */
    public Pessoa(String nome, int idade, double peso, double altura) {
        super(nome, idade);
        setPeso(peso);       // usa setter com validação
        setAltura(altura);   // usa setter com validação
        this.ativo = true;
    }

    // ── Getters ────────────────────────────────────────────────────────────

    public double  getPeso()   { return peso;   }
    public double  getAltura() { return altura; }
    public boolean isAtivo()   { return ativo;  }

    // ── Setters com validação ──────────────────────────────────────────────

    /** Setter com validação — lança exceção se o valor for inválido. */
    public void setPeso(double peso) {
        if (peso <= 0) {
            throw new EntradaInvalidaException("Peso deve ser positivo!");
        }
        this.peso = peso;
    }

    public void setAltura(double altura) {
        if (altura <= 0) {
            throw new EntradaInvalidaException("Altura deve ser positiva!");
        }
        this.altura = altura;
    }

    // ── Implementação da interface CalculadoraIMC ──────────────────────────

    /**
     * Calcula o IMC usando a fórmula: peso / (altura * altura).
     * Usa operadores aritméticos e tipos double.
     */
    @Override
    public double calcularIMC(double peso, double altura) {
        return peso / (altura * altura);
    }

    /**
     * Classifica o IMC conforme as faixas oficiais da OMS.
     * Usa estrutura condicional (if/else if) e operadores relacionais.
     */
    @Override
    public String classificarIMC(double imc) {
        if      (imc < 18.5) return "Abaixo do peso";
        else if (imc < 25.0) return "Peso normal";
        else if (imc < 30.0) return "Sobrepeso";
        else if (imc < 35.0) return "Obesidade grau I";
        else if (imc < 40.0) return "Obesidade grau II";
        else                 return "Obesidade grau III";
    }

    /**
     * Implementação do método abstrato herdado de PessoaBase.
     * Retorna uma String com as informações principais da pessoa.
     */
    @Override
    public String exibirPerfil() {
        return "Pessoa: " + nome
             + " | Idade: " + idade
             + " | Peso: "  + peso   + " kg"
             + " | Altura: " + altura + " m";
    }
}
