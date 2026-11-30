package mvcExample.model;

public class Ticket {

    private int id;
    private String description;
    private TicketState state;


    public Ticket (int id, String description, TicketState state){
        this.id = id;
        this.description = description;
        this.state = state;

    }

    public int getId() {

        return id;
    }

    public String getTexte() {

        return description;
    }

    public TicketState getState() {

        return state;
    }

    public void changeState ( TicketState state){
        this.state= state;
    }
    public void archive(){

        state.archive(this);
    }

    public void process(){

        state.process(this);
    }
}
