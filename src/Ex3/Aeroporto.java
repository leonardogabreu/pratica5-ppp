package Ex3;

public class Aeroporto implements Entidade{

    private CET cet;
    private float velocidadeVento;

    public Aeroporto(CET cet){
        this.cet = cet;
        if(cet !=null) velocidadeVento = cet.getVelocidadeVento();
    }

    public void update(float f) {
        this.velocidadeVento = f;
        System.out.println("Atualizando a velocidade do vento do Aeroporto para: " + f);
    }

    public float getVelocidadeVento(){
        return velocidadeVento;
    }

}
