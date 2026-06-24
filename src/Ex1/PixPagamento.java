package Ex1;

public class PixPagamento extends PagamentoStrategy{

    @Override
    public void realizaPagamento(){
        System.out.println("Realizando pagamento por PIX");
    }
}
