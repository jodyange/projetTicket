package mvcExample.view;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class View {
    private final Button creer = new Button( "Creer");
    private final Button traiter = new Button("Traiter");
    private final Button archiver = new Button("Archiver");
    private final TextField saisie = new TextField();

    public View(Stage stage) {
        HBox box = new HBox(10, creer, traiter, archiver);
        VBox racine = new VBox(10, saisie, box);
        saisie.setPromptText("Description du ticket");
        stage.setTitle("Gestion des tickets");
        stage.setScene(new Scene(racine, 700, 450));
        stage.show();

    }

    public void addOnCreate(EventHandler<ActionEvent> handler ){
        creer.setOnAction(handler);
    }

    public void addOnProcess(EventHandler<ActionEvent> handler ){
        traiter.setOnAction(handler);
    }

    public void addOnArchive(EventHandler<ActionEvent> handler){
        archiver.setOnAction(handler);
    }

    public String getTexte() {
    return saisie.getText();
    }
    
}
