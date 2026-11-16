package nihongodex.engine;

import java.io.*;
import java.util.ArrayList;

public class SaveFlashcards {
    private static final String PATH = "./src/main/java/nihongodex/saves/Flashcards.ngd";

    public static void save(){
        File f = new File(PATH);
        f.delete();

        try{
            f.createNewFile();
        } catch(Exception e)
        {
            e.printStackTrace();
        }

        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f))){


            oos.writeObject(FlashcardBuilder.getListe());
            if(f.exists()){
                System.out.println("Fichier sauvegardé!");
            } else {
                System.out.println("Problème rencontré.");
            }
        } catch(IOException e){
            e.printStackTrace();
        }
    }

    public static void load() throws FileNotFoundException {
        File f = new File(PATH);
        if(!f.exists()){
            throw new FileNotFoundException();
        }

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))){
            ArrayList<Flashcard> tempListe = (ArrayList<Flashcard>) ois.readObject();
            FlashcardBuilder.setListe(tempListe);
            System.out.println("Sauvegarde chargée!");
        } catch(IOException | ClassNotFoundException e){
            e.printStackTrace();
        }
    }

    public static void delete(){
        File f = new File(PATH);
        if(f.exists()){
            f.delete();
            IO.println("Sauvegarde supprimée.");
        } else {
            IO.println("Pas de sauvegarde à supprimer.");
        }
    }

}
