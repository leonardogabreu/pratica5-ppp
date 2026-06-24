package Ex2;

public class Main {
    public static void main(){
        CarrinhoCompras carrinhoCompras = new CarrinhoCompras();

        Item dado = new Item(1.5f, "dado");
        Item banana = new Item(2.5f, "banana");
        Item madeira = new Item(5, "madeira");
        Item teclado = new Item(100, "teclado");
        Item mouse = new Item(75, "mouse");

        carrinhoCompras.adicionaItem(mouse);
        carrinhoCompras.adicionaItem(teclado);

        carrinhoCompras.calculaTotal();
        carrinhoCompras.calculaFrete();
        carrinhoCompras.realizaPagamento();

        System.out.println();

        carrinhoCompras.setMetodoPagamento(new CartaoPagamento());
        carrinhoCompras.setFreteStrategy((new SedexFrete()));

        carrinhoCompras.calculaFrete();
        carrinhoCompras.realizaPagamento();

        carrinhoCompras.removeItem(0);

        carrinhoCompras.calculaTotal();
        carrinhoCompras.realizaPagamento();
    }



}
