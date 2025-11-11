package HightCoesion;
//a

public class ItemPedido {

    private Produto produto;
    private int quantidade;

    // Construtor: cria um item ligando um produto e uma quantidade
    public ItemPedido(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    // Calcula o subtotal (preço do produto * quantidade)
    public double calcularSubtotal() {
        return produto.getPreco() * quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }


}
