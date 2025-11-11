package HightCoesion;

// a

public class Produto {

    private String nome;
    private double preco;

    // Construtor: define nome e preço do produto
    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    // Métodos de acesso (getters)
    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }



}
