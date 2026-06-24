package Ex3;

public class CET {
    private float temperatura;
    private float umidadeRelativaDoAr;
    private float velocidadeVento;
    private UmidadeObserver umidadeObserver;
    private VelocidadeVentoObserver velocidadeVentoObserver;

    public CET(float temperatura, float umidadeRelativaDoAr, float velocidadeVento, UmidadeObserver umidadeObserver, VelocidadeVentoObserver velocidadeVentoObserver){
        this.temperatura = temperatura;
        this.umidadeRelativaDoAr = umidadeRelativaDoAr;
        this.velocidadeVento = velocidadeVento;
        this.umidadeObserver = umidadeObserver;
        this.velocidadeVentoObserver = velocidadeVentoObserver;
    }

    public void setTemperatura(float temperatura) {
        this.temperatura = temperatura;
        // temperaturaObserver.notifyObservers(tempereatura);
    }

    public void setUmidadeRelativaDoAr(float umidadeRelativaDoAr) {
        this.umidadeRelativaDoAr = umidadeRelativaDoAr;
        umidadeObserver.notifyObservers(umidadeRelativaDoAr);
    }

    public void setVelocidadeVento(float velocidadeVento) {
        this.velocidadeVento = velocidadeVento;
        velocidadeVentoObserver.notifyObservers(velocidadeVento);
    }

    public float getUmidadeRelativaDoAr(){
        return umidadeRelativaDoAr;
    }

    public float getVelocidadeVento(){
        return velocidadeVento;
    }


}
