import java.util.Objects;

public class Pessoa {

    String nome;
    int idade;

    // Construtor
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // Método equals
    @Override
    public boolean equals(Object obj) {

        // Verifica se é o mesmo objeto
        if (this == obj) {
            return true;
        }

        // Verifica se o objeto é nulo ou de outra classe
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        // Converte Object para Pessoa
        Pessoa pessoa = (Pessoa) obj;

        // Compara nome e idade
        return idade == pessoa.idade &&
                Objects.equals(nome, pessoa.nome);
    }

    // Método hashCode
    @Override
    public int hashCode() {
        return Objects.hash(nome, idade);
    }

    // Método para imprimir no console
    @Override
    public String toString() {
        return "Nome: " + nome + " | Idade: " + idade;
    }
}