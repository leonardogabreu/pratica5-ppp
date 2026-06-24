package Ex3;

public class Main {

    public static void main(){

        UmidadeObserver umidadeObserver = new UmidadeObserver();
        VelocidadeVentoObserver velocidadeVentoObserver = new VelocidadeVentoObserver();

        CET cet = new CET(30.5f, 0.5f, 10.0f, umidadeObserver, velocidadeVentoObserver);
        Aeroporto aeroporto = new Aeroporto(cet);
        PrefeituraDeUberlandia prefeituraDeUberlandia = new PrefeituraDeUberlandia(cet);

        umidadeObserver.addToObserversList(prefeituraDeUberlandia);
        velocidadeVentoObserver.addToObserversList(aeroporto);

        System.out.println("A umidade atualmente é: " + cet.getUmidadeRelativaDoAr());
        System.out.println("A velocidade do vento atualmente é: " + cet.getVelocidadeVento());

        System.out.println();

        System.out.println("A Prefeitura de Uberlândia registra a umidade: " + prefeituraDeUberlandia.getUmidade());
        System.out.println("O Aeroporto registra a velocidade do vento: " + aeroporto.getVelocidadeVento());

        System.out.println();

        // Alterando valores
        cet.setUmidadeRelativaDoAr(0.6f);
        cet.setVelocidadeVento(11.0f);

        System.out.println();

        System.out.println("A umidade atualmente é: " + cet.getUmidadeRelativaDoAr());
        System.out.println("A velocidade do vento atualmente é: " + cet.getVelocidadeVento());

        System.out.println();

        System.out.println("A Prefeitura de Uberlândia registra a umidade: " + prefeituraDeUberlandia.getUmidade());
        System.out.println("O Aeroporto registra a velocidade do vento: " + aeroporto.getVelocidadeVento());




    }
}
