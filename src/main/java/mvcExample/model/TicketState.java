package mvcExample.model;

public interface TicketState {

    void process (Ticket ticket);

    void archive (Ticket ticket);

    String name();
}
