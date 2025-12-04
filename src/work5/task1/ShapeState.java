package work5.task1;

/**
 * Represents the immutable internal state of a shape.
 */
public class ShapeState implements Memento {
    private final String color;
    private final int x, y;
    private final int sizeParam;

    public ShapeState(String color, int x, int y, int sizeParam) {
        this.color = color;
        this.x = x;
        this.y = y;
        this.sizeParam = sizeParam;
    }

    public String getColor() { return color; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getSizeParam() { return sizeParam; }
}