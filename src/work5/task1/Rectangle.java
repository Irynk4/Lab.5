package work5.task1;

/**
 * Concrete implementation of a Rectangle shape.
 */
public class Rectangle extends Shape {
    private int width;
    private int height;

    public Rectangle(String color, int x, int y, int width, int height) {
        super(color, x, y);
        this.width = width;
        this.height = height;
    }

    private class RectMemento implements Memento {
        final String c; final int px, py, w, h;
        RectMemento(String c, int px, int py, int w, int h) {
            this.c = c; this.px = px; this.py = py; this.w = w; this.h = h;
        }
    }

    @Override
    public Memento save() {
        return new RectMemento(color, x, y, width, height);
    }

    @Override
    public void restore(Memento m) {
        if (m instanceof RectMemento) {
            RectMemento s = (RectMemento) m;
            this.color = s.c;
            this.x = s.px;
            this.y = s.py;
            this.width = s.w;
            this.height = s.h;
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", W=" + width + ", H=" + height;
    }
}