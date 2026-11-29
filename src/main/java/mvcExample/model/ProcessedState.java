package mvcExample.model;

public class ProcessedState implements TicketState {

    // set archive

    @Override
    public void process(Ticket ticket) {
        throw new TicketException();
    }

    @Override
    public void archive(Ticket ticket) {
        ticket.changeState(new ArchivedState());
    }

    @Override
    public String name(){
        return "Processed";
    }
}
