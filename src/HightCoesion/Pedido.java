package HightCoesion;

public class Pedido {


    private ItemPedido[] itens = new ItemPedido[3];
    private int quantidadeItens = 0;

    // Adiciona um item ao pedido
    public void adicionarItem(ItemPedido item) {
        if (quantidadeItens < itens.length) {
            itens[quantidadeItens] = item;
            quantidadeItens++;
        } else {
            System.out.println("esta cheio");
        }
    }

    // Calcula o total somando todos os subtotais
    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < quantidadeItens; i++) {
            total += itens[i].calcularSubtotal();
        }
        return total;
    }

    // Exibe todos os itens do pedido
    public void mostrarItens() {
        System.out.println("=coisasa no carrinho=");
        for (int i = 0; i < quantidadeItens; i++) {
            ItemPedido item = itens[i];
            System.out.println(
                    item.getProduto().getNome() +
                            " - Quantidade: " + item.getQuantidade() +
                            " - total: R$ " + item.calcularSubtotal()
            );
        }
    }
}
