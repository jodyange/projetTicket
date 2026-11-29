package mvcExample.controller;

import mvcExample.model.Model;

public class ProcessCommand implements Command{

    private final Model model;
    private final int id;

    public ProcessCommand(Model model, int id) {
        this.model = model;
        this.id = id;
    }

    @Override
    public void execute() {
        model.process(id);
    }
}
