package mvcExample.view;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.scene.control.Button;


public class View {
    private final Button creer = new Button( "Creer");
    private final Button traiter = new Button("Traiter");
    private final Button archiver = new Button("Archiver");

    public View(Stage stage) {
        HBox box = new HBox(10, creer, traiter, archiver);
        stage.setTitle("Gestion des tickets");
        stage.setScene(new Scene(box, 700, 450));
        stage.show();

    }
    
    public void addOnCreate(EventHandler<ActionEvent> handler){
        creer.setOnAction(handler);
    }
    public void addOnProcess(EventHandler<ActionEvent> handler ){
        traiter.setOnAction(handler);
    }

    public void addOnArchive(EventHandler<ActionEvent> handler){
        archiver.setOnAction(handler);
    }
}
