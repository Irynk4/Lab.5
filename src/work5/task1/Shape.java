package work5.task1;

/**
 * Abstract base class for all graphic elements (Originator).
 */
public abstract class Shape {
    protected String color;
    protected int x, y;

    public Shape(String color, int x, int y) {
        this.color = color;
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the shape to a new position.
     * @param x the new X coordinate
     * @param y the new Y coordinate
     */
    public void move(int x, int y) {
        this.x = x;
        this.y = y;
        System.out.println(this.getClass().getSimpleName() + " moved to (" + x + "," + y + ")");
    }

    /**
     * Updates the color of the shape.
     * @param color the new color string
     */
    public void setColor(String color) {
        this.color = color;
        System.out.println(this.getClass().getSimpleName() + " changed color to " + color);
    }

    public abstract Memento save();
    public abstract void restore(Memento memento);

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " [Color=" + color + ", X=" + x + ", Y=" + y + "]";
    }
}