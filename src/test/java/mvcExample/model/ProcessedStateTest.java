package mvcExample.model;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProcessedStateTest {

    @Test
    void traiterUnTicketDejaTraite(){
        Ticket ticket = new Ticket(1,"test", new ProcessedState());
        assertThrows(TicketException.class, ticket::process);
    }

    @Test
    void EtatProcessed(){
        assertEquals ("Processed", new ProcessedState().name());
    }

    @Test
    void archiverUnTicketTraiteLArchive (){
        Ticket ticket = new Ticket(1,"test", new ProcessedState());
        ticket.getState().archive(ticket);
        assertEquals("Archived", ticket.getState().name());
    }
}
