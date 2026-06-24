package Ex3;

import java.util.ArrayList;

public class VelocidadeVentoObserver {

    private ArrayList<Entidade> observersList;

    public VelocidadeVentoObserver(){
        observersList = new ArrayList<Entidade>();
    }

    public void addToObserversList(Entidade e){
        if(observersList !=null) observersList.add(e);
    }

    public void notifyObservers(float velocidade){
        for(Entidade e : observersList){
            e.update(velocidade);
        }
    }

}
