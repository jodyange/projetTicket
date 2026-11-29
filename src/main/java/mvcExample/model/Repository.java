package mvcExample.model;

import java.util.*;


public interface Repository {

    Ticket create(Ticket ticket);

    List<Ticket> findAll();

    Optional<Ticket> findById(int id);

    void update(Ticket ticket);
}
