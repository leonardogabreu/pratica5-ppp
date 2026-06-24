package Ex2;

public class BoletoPagamento extends PagamentoStrategy {

    @Override
    public void realizaPagamento(){
        System.out.println("Realizando pagamento por Boleto");
    }
}
