package mvcExample.model;

public class ArchivedState implements TicketState {

    @Override
    public void process(Ticket ticket) {
        throw new TicketException(
            "ticket déjà traité"
        );
    }

    @Override
    public void archive(Ticket ticket) {
        throw new TicketException(
            "ticket deja archive"
        );
    }

    @Override
    public String name() {
        return "Archived";
    }
}