
package figuresystem.figureproject;
class RectangleFigure extends Figure {
    private double width, height;

    public RectangleFigure(double width, double height, String color, boolean filled) throws InvalidFigureException {
        super(color, filled);
        if (width <= 0 || height <= 0) throw new InvalidFigureException("Width/Height must be positive");
        this.width = width; this.height = height;
    }

   
    public double getArea() { return width * height; }


    public double getPerimeter() { return 2 * (width + height); }


    public void resize(double factor) throws InvalidFigureException {
        if (factor <= 0) throw new InvalidFigureException("Resize factor must be positive");
        width *= factor; height *= factor;
    }

   
    public String toString() { return "RectangleFigure[width=" + width + ", height=" + height + ", " + super.toString() + "]"; }
}

