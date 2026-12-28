package nihongodex.view;

import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import nihongodex.controller.vueController;

public class CreateFlashcardWindow extends Stage {
    private vueController c = vueController.getControllerInstance();

    public CreateFlashcardWindow(){
        VBox mainBox = new VBox();



        setScene(new Scene(mainBox));
        setTitle("Créer une flashcard");
        show();
    }
}
