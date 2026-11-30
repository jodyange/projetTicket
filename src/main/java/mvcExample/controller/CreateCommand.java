package mvcExample.controller;

import mvcExample.model.Model;

public class CreateCommand implements Command{
    private final Model model;
    private final String texte;

    public CreateCommand(Model model, String texte) {
        this.model = model;
        this.texte = texte;
    }

    @Override
    public void execute() {
        model.create(texte);
    }
}
