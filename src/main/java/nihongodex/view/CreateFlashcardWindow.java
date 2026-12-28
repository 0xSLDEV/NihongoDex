package nihongodex.view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import nihongodex.controller.vueController;
import nihongodex.engine.Factory;
import javafx.scene.layout.Pane;

public class CreateFlashcardWindow extends Stage {
    private vueController c = vueController.getControllerInstance();

    private TextField kanjiField = new TextField();
    private TextField kanaField = new TextField();
    private TextField romajiField = new TextField();
    private TextField frenchField = new TextField();

    private Button createButton = new Button();

    public CreateFlashcardWindow(){
        VBox mainBox = new VBox();
        mainBox.setSpacing(5);
        mainBox.setAlignment(Pos.CENTER);

        Label kanjiText = new Label("Mot");
        Label kanaText = new Label("Mot en kana");

        kanjiField.setMaxWidth(150);
        kanjiField.setPromptText("Entrez le mot à retenir");
        kanjiField.setOnKeyPressed(e -> {
            System.out.println("Clic fait");
            IO.println("texte trouvé: [" + kanjiField.getText() + "]");
            IO.println("texte event: [" + e.getText() + "]");
            if(Factory.needsKana(kanjiField.getText())){
                if(!mainBox.getChildren().contains(kanaField)){
                    mainBox.getChildren().remove(createButton);
                    mainBox.getChildren().addAll(kanaText, kanaField, createButton);
                }
                IO.println("KANJI TROUVE");
            } else {
                mainBox.getChildren().removeAll(kanaText, kanaField);
            }
        });


        kanaField.setMaxWidth(150);
        kanaField.setPromptText("Kanji détecté(s), veuillez entrer une transcription en kana.");

        Label romajiText = new Label("Mot en romaji");
        romajiField.setMaxWidth(150);
        romajiField.setPromptText("Entrez la transcription en romaji");

        Label frenchText = new Label("Mot en français");
        frenchField.setMaxWidth(150);
        frenchField.setPromptText("Entrez la traduction en français");

        createButton.setText("Créer");
        createButton.setOnAction(e -> {
            if(kanjiField.getText().isBlank() || (Factory.needsKana(kanjiField.getText()) && kanaField.getText().isBlank()) || romajiField.getText().isBlank() || frenchField.getText().isEmpty()){
                Alert alerte = new Alert(Alert.AlertType.ERROR);
                alerte.setHeaderText("Paramètre manquant");
                alerte.setContentText("Le contenu d'un des paramètres est vide. Veuillez revérifier les données entrées pour continuer.");
                alerte.show();
            } else {
                c.clicCreateConfirmer(kanjiField.getText(), kanaField.getText(), romajiField.getText(), frenchField.getText());
            }
        });

        mainBox.getChildren().addAll(kanjiText, kanjiField, romajiText, romajiField, frenchText, frenchField, createButton);

        setScene(new Scene(mainBox, 400, 250));
        setTitle("Créer une flashcard");
        show();
    }
}
