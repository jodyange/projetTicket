package mvcExample.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * pour stocker les tickets dans une liste juste pendant l'execution
 */
public class InMemoryRepository implements Repository {

    private final List<Ticket> tickets = new ArrayList<>();
    private int nextId = 1;

    @Override
    public Ticket create(Ticket ticket) {
        Ticket savedTicket = new Ticket(
            nextId,
            ticket.getTexte(),
            ticket.getState()
        );

        tickets.add(savedTicket);
        nextId++;

        return savedTicket;
    }

    @Override
    public List<Ticket> findAll() {
        return new ArrayList<>(tickets);
    }

    @Override
    public Optional<Ticket> findById(int id) {
        for (Ticket ticket : tickets) {
            if (ticket.getId() == id) {
                return Optional.of(ticket);
            }
        }

        return Optional.empty();
    }

    @Override
    public void update(Ticket updatedTicket) {
        for (int i = 0; i < tickets.size(); i++) {
            if (tickets.get(i).getId() == updatedTicket.getId()) {
                tickets.set(i, updatedTicket);
                return;
            }
        }

        throw new TicketException("Ticket introuvable.");
    }
}
