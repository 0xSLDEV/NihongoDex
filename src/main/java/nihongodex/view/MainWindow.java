package nihongodex.view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainWindow {
    public MainWindow(Stage stage){
        VBox mainBox = new VBox();
        mainBox.setAlignment(Pos.CENTER);

        Label bvn = new Label("Bienvenue");
        Label question = new Label("Que voulez-vous faire?");

        Button create = new Button("Créer une flashcard");
        Button view = new Button("Voir mon jeu de cartes");

        create.getStyleClass().add("button");

        HBox vueHorizontale = new HBox();
        vueHorizontale.setAlignment(Pos.CENTER);
        Button save = new Button("Sauvegarder");
        Button load = new Button("Charger");

        vueHorizontale.getChildren().addAll(save, load);
        mainBox.getChildren().addAll(bvn, question, create, view, vueHorizontale);

        Scene scene = new Scene(mainBox, 1600, 900);
        scene.getStylesheets().add(MainWindow.class.getResource("style.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("NihongoDex v0.0.1");
        stage.show();
    }
}
