package Ex3;

public class PrefeituraDeUberlandia implements Entidade{

    private CET cet;
    private float umidade;

    public PrefeituraDeUberlandia(CET cet){
        this.cet = cet;
        if(cet !=null) umidade = cet.getUmidadeRelativaDoAr();
        }

    public void update(float f) {
        this.umidade = f;
        System.out.println("Atualizando a umidade da Prefeitura para: " + f);
    }

    public float getUmidade(){
        return umidade;
    }
}
