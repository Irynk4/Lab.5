package work5.task1;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * The GraphicEditor class acts as the Caretaker.
 * It manages a collection of shapes and the history of their states.
 */
public class GraphicEditor {
    private List<Shape> shapes = new ArrayList<>();
    private Stack<Memento> history = new Stack<>();

    public void addShape(Shape shape) {
        shapes.add(shape);
    }

    public void save() {
        List<Memento> states = new ArrayList<>();
        for (Shape s : shapes) {
            states.add(s.save());
        }
        history.push(new EditorMemento(states));
        System.out.println(">>> Editor state saved.");
    }

    public void undo() {
        if (history.isEmpty()) {
            System.out.println(">>> No saved states to restore.");
            return;
        }

        Memento m = history.pop();
        if (m instanceof EditorMemento) {
            EditorMemento em = (EditorMemento) m;
            List<Memento> states = em.getStates();

            for (int i = 0; i < shapes.size(); i++) {
                if (i < states.size()) {
                    shapes.get(i).restore(states.get(i));
                }
            }
            System.out.println(">>> Editor state restored (Undo).");
        }
    }

    public void printStatus() {
        System.out.println("\nCurrent Canvas State:");
        for (Shape s : shapes) {
            System.out.println(" - " + s);
        }
        System.out.println("---------------------------");
    }
}