package nihongodex.engine;

import javafx.stage.FileChooser;
import nihongodex.view.VueObservable;

import javax.swing.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FlashcardManager {
    private ArrayList<Flashcard> listeCartes = Factory.initializeDefaultFlashcards();
    private final String PATH = "./src/main/java/nihongodex/saves/Flashcards.ngd";

    private final List<VueObservable> listeAbonnes = new ArrayList<>();

    public ArrayList<Flashcard> getListe() {
        return this.listeCartes;
    }

    public void abonner(VueObservable vue){
        listeAbonnes.add(vue);
    }
    public void desabonner(VueObservable vue){
        listeAbonnes.remove(vue);
    }
    public void notifyObservers(){
        for(VueObservable vue: listeAbonnes){ vue.update(this.getListe()); }
    }

    public void setListe(ArrayList<Flashcard> tempListe) {
        this.listeCartes = tempListe;
    }

    public boolean addFlashcard(Flashcard f){
        if(this.listeCartes.contains(f)) return false;
        this.listeCartes.add(f);
        return true;
    }

    public void save(){
        File f = new File(this.PATH);
        f.delete();

        try{
            f.createNewFile();
        } catch(Exception e) {e.printStackTrace();}

        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f))){
            oos.writeObject(this.getListe());
            if(f.exists()){
                System.out.println("Fichier sauvegardé!");
            } else {
                System.out.println("Problème rencontré.");
            }
        } catch(IOException e){
            e.printStackTrace();
        }
    }

    public void load() {
        FileChooser fc = new FileChooser();
        fc.setTitle("Charger un paquet");
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Paquets NihongoDex", "*.ngd"));

        File f = fc.showOpenDialog(null);
        if(f == null) {
            IO.println("null détecté, sortie");
            return;
        }

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))){
            ArrayList<Flashcard> tempListe = (ArrayList<Flashcard>) ois.readObject();
            this.setListe(tempListe);
            System.out.println("Sauvegarde chargée!");
        } catch(IOException | ClassNotFoundException e){
            e.printStackTrace();
        }
    }

    public void delete(){
        File f = new File(this.PATH);
        if(f.exists()){
            f.delete();
            IO.println("Sauvegarde supprimée.");
        } else {
            IO.println("Pas de sauvegarde à supprimer.");
        }
    }
}
