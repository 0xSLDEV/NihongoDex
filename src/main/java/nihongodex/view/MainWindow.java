package nihongodex.view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import nihongodex.controller.vueController;
import nihongodex.engine.Flashcard;

import java.util.List;

public class MainWindow implements VueObservable {

    private vueController c;
    private VBox flashcardBox;

    public MainWindow(Stage stage){
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new java.io.PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));


        c = vueController.getControllerInstance();
        c.abonner(this);
        VBox mainBox = new VBox();
        mainBox.setAlignment(Pos.TOP_CENTER);

        MenuBar barre = new MenuBar();

        Menu menuFlashcard = new Menu("Flashcards");
        Menu menuPaquet = new Menu("Paquet");

        MenuItem itemCreate = new MenuItem("Créer une flashcard");
        itemCreate.setOnAction(e -> {
            c.clicCreate();
        });

        MenuItem itemLoad = new MenuItem("Charger un paquet");
        itemLoad.setOnAction(e -> {
            FileChooser fc = new FileChooser();
            fc.setTitle("Charger un paquet");
            fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Paquets NihongoDex", "*.ngd"));
            c.clicLoad(fc.showOpenDialog(null));
        });
        MenuItem itemExport = new MenuItem("Exporter un paquet");
        itemExport.setOnAction(e -> {
            FileChooser fc = new FileChooser();
            fc.setTitle("Exporter un paquet");
            fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Paquets NihongoDex", "*.ngd"));

            c.clicExport(fc.showSaveDialog(null));
        });

        flashcardBox = new VBox();

        menuFlashcard.getItems().add(itemCreate);
        menuPaquet.getItems().addAll(itemLoad, itemExport);

        barre.getMenus().addAll(menuFlashcard, menuPaquet);

        mainBox.getChildren().addAll(barre, flashcardBox);
        Scene scene = new Scene(mainBox, 1000, 500);
        scene.getStylesheets().add(MainWindow.class.getResource("style.css").toExternalForm());

        c.notifyObservers();

        stage.setScene(scene);
        stage.setTitle("NihongoDex v0.0.1");
        stage.show();
    }

    public void update(List<Flashcard> cardList) {
        flashcardBox.getChildren().clear();
        for(Flashcard f: cardList){
            Label l = new Label(f.toString() + "\n");
            l.setFont(new Font(15));
            flashcardBox.getChildren().add(l);
        }
    }
}
