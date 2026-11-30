package mvcExample.model;

public class SubmittedState implements TicketState {
    @Override
    public void process(Ticket ticket) {
        ticket.changeState(new ProcessedState());
    }

    @Override
    public void archive(Ticket ticket){
        throw new TicketException();
    }
   
    @Override
    public String name(){
        return "Submitted";
    }

}