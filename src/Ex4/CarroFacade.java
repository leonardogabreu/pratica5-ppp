package Ex4;

public class CarroFacade {
    private Motor motor;
    private Porta porta;
    private CintoDeSeguranca cinto;
    private Farol farol;
    private Radio radio;

    public CarroFacade() {
        this.motor = new Motor();
        this.porta = new Porta();
        this.cinto = new CintoDeSeguranca();
        this.farol = new Farol();
        this.radio = new Radio();
    }

    public void dirigir() {
        System.out.println("Preparando o carro para dirigir");
        motor.ligar();
        porta.trancar();
        cinto.travar();
        farol.acender();
        radio.ligar();
        radio.sintonizar("102.3 FM");
    }

    public void finalizarCorrida() {
        System.out.println("Finalizando corrida");
        motor.desligar();
        porta.destrancar();
        cinto.destravar();
        farol.apagar();
        radio.desligar();
    }
}
