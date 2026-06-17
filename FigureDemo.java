
package figuresystem.figureproject;
public class FigureDemo {
    public static void printAreas(Figure[] figures) {
        for (Figure f : figures) {
            System.out.println(f + " Area=" + f.getArea());
        }
    }

    public static Figure largest(Figure[] figures) {
        Figure max = figures[0];
        for (Figure f : figures) {
            if (f.getArea() > max.getArea()) max = f;
        }
        return max;
    }
public static void main(String[] args) {
        try {
            Figure[] figures = {
                new CircleFigure(5, "red", true),
                new RectangleFigure(4, 6, "blue", false),
                new TriangleFigure(3, 4, 5, "green", true)
            };
            printAreas(figures);
            System.out.println("Largest figure: " + largest(figures));

            // Demonstrate exception
            try {
                Figure badTriangle = new TriangleFigure(1, 2, 10, "black", false);
            } catch (InvalidFigureException e) {
                System.out.println("Caught exception: " + e.getMessage());
            }

        } catch (InvalidFigureException e) {
            System.out.println("Error creating figure: " + e.getMessage());
        }
    }
}

