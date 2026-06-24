package Ex2;

public class CartaoPagamento extends PagamentoStrategy {

    @Override
    public void realizaPagamento(){
        System.out.println("Realizando pagamento por Cartão");
    }
}
