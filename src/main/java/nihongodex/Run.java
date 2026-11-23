package nihongodex;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import nihongodex.view.MainWindow;

public class Run extends Application {
    public void start(Stage stage){
        MainWindow main = new MainWindow(stage);
    }
}