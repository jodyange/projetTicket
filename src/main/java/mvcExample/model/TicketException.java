package mvcExample.model;

public class TicketException extends  RuntimeException {

    public TicketException (){

    }

    public TicketException( String message){
        super(message);
    }
}
