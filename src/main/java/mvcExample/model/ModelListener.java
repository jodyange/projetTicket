package mvcExample.model;

import java.util.List;


public interface ModelListener {

    void onTicketsChanged(List<Ticket> tickets);

    void onTicketCreated();

    void onError(String message);
}
