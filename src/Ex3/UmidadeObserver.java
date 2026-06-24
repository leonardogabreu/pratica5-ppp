package Ex3;

import java.util.ArrayList;

public class UmidadeObserver {
    private ArrayList<Entidade> observersList;

    public UmidadeObserver(){
        observersList = new ArrayList<Entidade>();
    }

    public void addToObserversList(Entidade e){
        if(observersList !=null) observersList.add(e);
    }

    public void notifyObservers(float f){
        for(Entidade e : observersList){
            e.update(f);
        }
    }
}
