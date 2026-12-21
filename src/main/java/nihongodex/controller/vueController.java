package nihongodex.controller;

import nihongodex.engine.FlashcardManager;
import nihongodex.view.VueObservable;

public class vueController {
    private static vueController c;
    private static final FlashcardManager fm = new FlashcardManager();

    private vueController(){};

    public static vueController getControllerInstance(){
        if(c == null){
            c = new vueController();
        }
        return c;
    }

    public void abonner(VueObservable vue){
        fm.abonner(vue);
    }
    public void desabonner(VueObservable vue){
        fm.desabonner(vue);
    }

    public void clicCreate() {

    }

    public void clicLoad() {
        fm.load();
        fm.notifyObservers();
    }
}
