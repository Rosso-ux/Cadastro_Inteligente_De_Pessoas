import java.util.HashSet;

public class Main {

    public static void main(String[] args) {

        HashSet<Pessoa> pessoas = new HashSet<>();

        // Adicionando pessoas
        pessoas.add(new Pessoa("João", 20));
        pessoas.add(new Pessoa("Maria", 25));
        pessoas.add(new Pessoa("João", 20));
        pessoas.add(new Pessoa("Carlos", 30));
        pessoas.add(new Pessoa("Maria", 25));

        // Quantidade final
        System.out.println("\nQuantidade de pessoas no conjunto: " + pessoas.size());

        System.out.println("\nPessoas cadastradas:");

        // Exibindo pessoas
        for (Pessoa pessoa : pessoas) {
            System.out.println(pessoa);
        }

        // Explicação
        System.out.println("\nExplicação:");
        System.out.println("O HashSet não permite elementos duplicados.");
        System.out.println("Como os métodos equals() e hashCode() foram sobrescritos,");
        System.out.println("o sistema conseguiu identificar pessoas com mesmo nome e idade.");
        System.out.println("Por isso, os registros repetidos não foram adicionados.");
    }
}