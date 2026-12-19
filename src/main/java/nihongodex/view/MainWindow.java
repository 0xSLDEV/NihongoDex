package nihongodex.view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import nihongodex.controller.vueController;

public class MainWindow implements VueObservable {

    private vueController c;

    public MainWindow(Stage stage){
        c = vueController.getControllerInstance();
        c.abonner(this);
        VBox mainBox = new VBox();
        mainBox.setAlignment(Pos.CENTER);

        Label bvn = new Label("Bienvenue");
        Label question = new Label("Que voulez-vous faire?");

        Button create = new Button("Créer une flashcard");
        create.setOnAction(e -> {
            c.clicCreate();
        });
        Button view = new Button("Voir mon jeu de cartes");

        create.getStyleClass().add("button");
        mainBox.getStyleClass().add("background");

        HBox vueHorizontale = new HBox();
        vueHorizontale.setAlignment(Pos.CENTER);
        Button save = new Button("Sauvegarder");
        Button load = new Button("Charger");

        vueHorizontale.getChildren().addAll(save, load);
        mainBox.getChildren().addAll(bvn, question, create, view, vueHorizontale);

        Scene scene = new Scene(mainBox, 1000, 500);
        scene.getStylesheets().add(MainWindow.class.getResource("style.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("NihongoDex v0.0.1");
        stage.show();
    }

    @Override
    public void update() {}
}
