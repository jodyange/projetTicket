package mvcExample.model;

public class Model {

    private final Repository repository;
    private ModelListener listener;

    public Model(Repository repository) {
        this.repository = repository;
    }

    public void setListener(ModelListener listener) {
        this.listener = listener;
    }

    public void process (int id){
        // TODO : à compléter, en attente de faire Repository  et ModelListener

    }
}
