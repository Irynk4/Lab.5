package work5.task1;

/**
 * Concrete implementation of a Triangle shape.
 */
public class Triangle extends Shape {
    private int size;

    public Triangle(String color, int x, int y, int size) {
        super(color, x, y);
        this.size = size;
    }

    @Override
    public Memento save() {
        return new ShapeState(color, x, y, size);
    }

    @Override
    public void restore(Memento m) {
        if (m instanceof ShapeState) {
            ShapeState s = (ShapeState) m;
            this.color = s.getColor();
            this.x = s.getX();
            this.y = s.getY();
            this.size = s.getSizeParam();
        }
    }
}