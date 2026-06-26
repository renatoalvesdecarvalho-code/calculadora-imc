/**
 * Classe Abstrata PessoaBase
 * Serve de molde para subclasses. Não pode ser instanciada diretamente.
 * Conceitos praticados: Classe abstrata, método abstrato,
 *                       herança de atributos, encapsulamento.
 */
public abstract class PessoaBase {

    // Atributos com visibilidade 'protected' — acessíveis pelas subclasses
    protected String nome;
    protected int    idade;

    /**
     * Construtor que inicializa nome e idade.
     */
    public PessoaBase(String nome, int idade) {
        this.nome  = nome;
        this.idade = idade;
    }

    /**
     * Método ABSTRATO — cada subclasse DEVE implementar à sua maneira.
     * @return String com as informações principais da pessoa
     */
    public abstract String exibirPerfil();

    // Getters concretos — herdados e reutilizados por todas as subclasses
    public String getNome()  { return nome;  }
    public int    getIdade() { return idade; }
}
