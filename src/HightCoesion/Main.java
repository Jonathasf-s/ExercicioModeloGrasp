package HightCoesion;

public class Main {
    public static void main(String[] args) {
//a
        Produto p1 = new Produto("goiaba", 3.0);
        Produto p2 = new Produto("Abacaxi", 12.0);


        ItemPedido item1 = new ItemPedido(p1, 2);
        ItemPedido item2 = new ItemPedido(p2, 1);

        Pedido pedido = new Pedido();
        pedido.adicionarItem(item1);
        pedido.adicionarItem(item2);


        pedido.mostrarItens();
        System.out.println("------------------------------");
        System.out.println("Total do pedido: R$ " + pedido.calcularTotal());
    }
}
