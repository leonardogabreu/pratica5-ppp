package Ex1;

import java.util.ArrayList;
import java.util.List;

public class CarrinhoCompras {

    private ArrayList<Item> listaDeItens;
    private PagamentoStrategy metodoPagamento;

    public CarrinhoCompras(){
        listaDeItens = new ArrayList<Item>();
        this.metodoPagamento = new PixPagamento();
    }

    public CarrinhoCompras(PagamentoStrategy metodoPagamento){
        listaDeItens = new ArrayList<Item>();
        this.metodoPagamento = metodoPagamento;
    }

    public void setMetodoPagamento(PagamentoStrategy metodoPagamento){
        this.metodoPagamento = metodoPagamento;
    }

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
}
