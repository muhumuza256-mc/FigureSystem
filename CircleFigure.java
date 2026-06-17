
package figuresystem.figureproject;
class CircleFigure extends Figure {
    private double radius;

    public CircleFigure(double radius, String color, boolean filled) throws InvalidFigureException {
        super(color, filled);
        if (radius <= 0) throw new InvalidFigureException("Radius must be positive");
        this.radius = radius;
    }

    public double getArea() { return Math.PI * radius * radius; }

    public double getPerimeter() { return 2 * Math.PI * radius; }

    
    public void resize(double factor) throws InvalidFigureException {
        if (factor <= 0) throw new InvalidFigureException("Resize factor must be positive");
        radius *= factor;
    }

    public String toString() { return "CircleFigure[radius=" + radius + ", " + super.toString() + "]"; }
}

