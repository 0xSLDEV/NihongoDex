package nihongodex.controller;

import nihongodex.engine.Flashcard;
import nihongodex.engine.FlashcardManager;
import nihongodex.view.CreateFlashcardWindow;
import nihongodex.view.VueObservable;

import java.io.File;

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
        new CreateFlashcardWindow();
    }

    public void clicCreateConfirmer(String kanji, String kana, String romaji, String french){
        fm.addFlashcard(new Flashcard(kanji, kana, romaji, french));
        notifyObservers();
    }

    public void clicLoad(File f) {
        fm.load(f);
        notifyObservers();
    }

    public void notifyObservers(){
        fm.notifyObservers();
    }

    public void clicExport(File f) {
        fm.save(f);
    }
}