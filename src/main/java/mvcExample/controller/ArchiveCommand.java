package mvcExample.controller;

import java.util.Objects;

import mvcExample.model.Model;

/**
 * Commande qui demande au modèle de classer un ticket.
 * La règle de transition d'état reste dans le modèle (pattern State).
 */
public class ArchiveCommand implements Command {

    private final Model model;
    private final int id;

    public ArchiveCommand(Model model, int id) {
        this.model = Objects.requireNonNull(model, "Le modèle est obligatoire.");
        this.id = id;
    }

    @Override
    public void execute() {
        model.archive(id);
    }
}
