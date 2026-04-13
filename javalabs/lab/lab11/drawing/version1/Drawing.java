package drawing.version1;

import java.util.ArrayList;
import shapes.Circle;
import shapes.Rectangle;
import shapes.Square;

public class Drawing {

	private ArrayList<Circle> circles = new ArrayList<Circle>();
	private ArrayList<Rectangle> rectangles = new ArrayList<Rectangle>();
	private ArrayList<Square> squares = new ArrayList<Square>();

	public double calculateTotalArea() {
		double totalArea = 0;

		for (Circle circle : circles) {
			totalArea += circle.area();
		}

		for (Rectangle rect : rectangles) {
			totalArea += rect.area();
		}

		for (Square square : squares) {
			totalArea += square.area();
		}

		return totalArea;
	}

	public void addCircle(Circle a) {
		circles.add(a);
	}

	public void addRectangle(Rectangle b) {
		rectangles.add(b);
	}

	public void addSquare(Square c) {
		squares.add(c);
	}
}
