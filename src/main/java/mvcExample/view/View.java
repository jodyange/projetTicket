package mvcExample.view;

import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class View {

    public View(Stage stage) {
        stage.setTitle("Gestion des tickets");
        stage.setScene(new Scene(new Pane(), 700, 450));
    }
}
