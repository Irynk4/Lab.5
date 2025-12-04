package work5.task1;

import java.util.List;

/**
 * Memento implementation for the entire editor state.
 * Stores a list of mementos for individual shapes.
 */
public class EditorMemento implements Memento {
    private final List<Memento> shapeStates;

    public EditorMemento(List<Memento> states) {
        this.shapeStates = states;
    }

    public List<Memento> getStates() {
        return shapeStates;
    }
}