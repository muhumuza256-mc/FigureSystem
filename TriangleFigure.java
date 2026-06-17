
package figuresystem.figureproject;

class TriangleFigure extends Figure {
    private double a, b, c;

    public TriangleFigure(double a, double b, double c, String color, boolean filled) throws InvalidFigureException {
        super(color, filled);
        if (a <= 0 || b <= 0 || c <= 0) throw new InvalidFigureException("Sides must be positive");
        if (a + b <= c || a + c <= b || b + c <= a) throw new InvalidFigureException("Triangle inequality violated");
        this.a = a; this.b = b; this.c = c;
    }

    
    public double getArea() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    
    public double getPerimeter() { return a + b +
    public void resize(double factor) throws InvalidFigureException {
        if (factor <= 0) throw new InvalidFigureException("Resize factor must be positive");
        a *= factor; b *= factor; c *= factor;
    }
    public String toString() { return "TriangleFigure[sides=" + a + "," + b + "," + c + ", " + super.toString() + "]"; }
}
