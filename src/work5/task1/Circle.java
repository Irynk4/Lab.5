package work5.task1;

/**
 * Concrete implementation of a Circle shape.
 */
public class Circle extends Shape {
    private int radius;

    public Circle(String color, int x, int y, int radius) {
        super(color, x, y);
        this.radius = radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
        System.out.println("Circle radius changed to " + radius);
    }

    @Override
    public Memento save() {
        return new ShapeState(color, x, y, radius);
    }

    @Override
    public void restore(Memento m) {
        if (m instanceof ShapeState) {
            ShapeState state = (ShapeState) m;
            this.color = state.getColor();
            this.x = state.getX();
            this.y = state.getY();
            this.radius = state.getSizeParam();
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", Radius=" + radius;
    }
}