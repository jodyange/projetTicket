package mvcExample;

import java.sql.Connection;
import javafx.application.Application;
import javafx.stage.Stage;
import mvcExample.controller.Controller;
import mvcExample.database.PostgresConnection;
import mvcExample.model.InMemoryRepository;
import mvcExample.model.Model;
import mvcExample.model.Ticket;
import mvcExample.view.View;

public class Main extends Application {

    private Connection connection;

    @Override
    public void start(Stage stage) throws Exception {
        // Connexion PostgreSQL facultative, configuree au lancement.
        if (getParameters().getRaw().contains("--postgres")) {
            connection = PostgresConnection.open(getParameters().getNamed());
            System.out.println("Connexion PostgreSQL etablie.");
        }

        // Aucune interaction MVC n'est encore programmee.
        new Model(new InMemoryRepository());
        View view = new View(stage);
        new Controller(view);
        stage.show();
    }

    @Override
    public void stop() throws Exception {
        if (connection != null) {
            connection.close();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
