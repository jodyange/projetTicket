package mvcExample.model;

import java.util.Optional;

public class Model {

    private final Repository repository;
    private ModelListener listener;

    public Model(Repository repository) {
        this.repository = repository;
    }

    public void setListener(ModelListener listener) {
        this.listener = listener;
    }

    private Ticket trouve (int id){
        Optional<Ticket> trouve = repository.findById(id);
        if (trouve.isEmpty()) {
            throw new TicketException("Ticket introuvable");
        }
        return trouve.get();

    }

    public void create (String texte){
        try{
            repository.create(new Ticket(0,texte,new SubmittedState()));
            listener.onTicketCreated();
            listener.onTicketsChanged(repository.findAll());
        }catch (TicketException e){
            reportError(e);
        }
    }

    public void process (int id){
        try {
            Ticket ticket = trouve(id);
            ticket.process();
            repository.update(ticket);
            listener.onTicketsChanged(repository.findAll());
        }catch (TicketException e){
            reportError(e);
        }
    }

    public void archive(int id) {
        try {
            Ticket ticket = trouve(id);
            ticket.archive();
            repository.update(ticket);
            listener.onTicketsChanged(repository.findAll());
        }catch (TicketException e){
            reportError(e);
        }
    }


    public void reportError (Exception e) {
        listener.onError(e.getMessage());
    }

}
