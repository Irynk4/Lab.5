package work5.task1;

/**
 * Main entry point for the Vector Editor application (Task 1).
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== TASK 1: VECTOR EDITOR / MEMENTO PATTERN ===");
        GraphicEditor editor = new GraphicEditor();

        Circle c = new Circle("Red", 10, 10, 5);
        Rectangle r = new Rectangle("Blue", 20, 20, 10, 20);

        editor.addShape(c);
        editor.addShape(r);
        editor.printStatus();

        editor.save();

        System.out.println("\n[Modifying attributes...]");
        c.move(50, 50);
        c.setColor("Green");
        r.setColor("Yellow");

        editor.printStatus();

        editor.save();

        System.out.println("\n[Modifying attributes again...]");
        c.setRadius(25);

        editor.printStatus();

        editor.undo();
        editor.printStatus();

        editor.undo();
        editor.printStatus();
    }
}