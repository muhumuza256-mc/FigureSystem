
package figuresystem.figureproject;
public abstract class Figure {
    protected String color = "white";
    protected boolean filled;

    public Figure() { }

    public Figure(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public abstract double getArea();
    public abstract double getPerimeter();
    public abstract void resize(double factor);

   
    public String toString() {
        return "Figure[color=" + color + ", filled=" + filled + "]";
    }
}

