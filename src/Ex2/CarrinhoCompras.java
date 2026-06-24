package Ex2;

import java.util.ArrayList;

public class CarrinhoCompras {

    private ArrayList<Item> listaDeItens;
    private PagamentoStrategy metodoPagamento;
    private FreteStrategy freteStrategy;

    // Sem args
    public CarrinhoCompras(){
        listaDeItens = new ArrayList<Item>();
        this.metodoPagamento = new PixPagamento();
        this.freteStrategy = new NormalFrete();
    }

    // Com 2 args
    public CarrinhoCompras(PagamentoStrategy metodoPagamento, FreteStrategy freteStrategy){
        listaDeItens = new ArrayList<Item>();
        this.metodoPagamento = metodoPagamento;
        this.freteStrategy = freteStrategy;
    }

    public void setMetodoPagamento(PagamentoStrategy metodoPagamento){
        this.metodoPagamento = metodoPagamento;
    }

    public void setFreteStrategy(FreteStrategy freteStrategy){ this.freteStrategy = freteStrategy; }

    public void adicionaItem(Item item){
        System.out.println("Adicionando item: " + item.nome + " ao carrinho");
        listaDeItens.add(item);
    }

    public void removeItem(int index){
        System.out.println("Removendo item do carrinho");
        listaDeItens.remove(index);
    }

    public float calculaTotal(){
        System.out.println("Calculando total");

        float soma = 0;

        for(Item item : listaDeItens){
            soma += item.valor;
        }

        return soma;
    }

    public void realizaPagamento(){
        metodoPagamento.realizaPagamento();
    }

    public void calculaFrete(){
        freteStrategy.calculaFrete();
    }
}
