package Ex4;

public class Main {
    public static void main(String[] args) {

        CarroFacade meuCarro = new CarroFacade();
        meuCarro.dirigir();

        System.out.println();
        System.out.println("Dirigindo...");
        System.out.println();

        meuCarro.finalizarCorrida();
    }
}
