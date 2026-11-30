package mvcExample.controller;

import mvcExample.model.Model;

public class ArchiveCommand implements Command {

    private final Model model;
    private final int id;

    public ArchiveCommand(Model model, int id) {
        this.model = model;
        this.id = id;
    }

    @Override
    public void execute() {
        model.archive(id);
    }
}