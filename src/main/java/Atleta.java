/**
 * Classe Atleta — Herança Multinível + Polimorfismo
 * Cadeia: Atleta → Pessoa → PessoaBase
 * A subclasse reutiliza tudo das superclasses e sobrescreve
 * apenas o que precisa de comportamento diferente.
 * Conceitos praticados: Herança multinível, polimorfismo,
 *                       sobrescrita com @Override, reutilização via super().
 */
public class Atleta extends Pessoa {

    // Atributo privado exclusivo do Atleta
    private String modalidade;

    /**
     * Construtor que recebe nome, idade, peso, altura e modalidade.
     * Usa super() para delegar os quatro primeiros ao construtor de Pessoa.
     */
    public Atleta(String nome, int idade, double peso,
                  double altura, String modalidade) {
        super(nome, idade, peso, altura);
        this.modalidade = modalidade;
    }

    public String getModalidade() { return modalidade; }

    /**
     * POLIMORFISMO — sobrescreve classificarIMC() com critérios
     * adequados para atletas, que possuem mais massa muscular
     * e índices distintos dos parâmetros da população geral.
     * O mesmo método se comporta de forma diferente dependendo
     * do tipo do objeto em runtime.
     */
    @Override
    public String classificarIMC(double imc) {
        if      (imc < 20.0) return "Abaixo do ideal para atleta";
        else if (imc < 27.0) return "Ideal para atleta";
        else                 return "Acima do ideal para atleta";
    }

    /**
     * Sobrescreve exibirPerfil() para incluir a modalidade,
     * reutilizando o resultado de super.exibirPerfil() como base.
     */
    @Override
    public String exibirPerfil() {
        return super.exibirPerfil() + " | Modalidade: " + modalidade;
    }
}
