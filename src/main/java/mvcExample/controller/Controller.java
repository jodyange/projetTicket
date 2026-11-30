package mvcExample.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import mvcExample.view.View;

public class Controller {

    public Controller(View view) {
        view.addOnCreate(clic -> System.out.println("Ticket cree"));
        view.addOnProcess(clic -> System.out.println("Ticket en cours"));
        view.addOnArchive(clic -> System.out.println("Ticket archive"));
    }
}