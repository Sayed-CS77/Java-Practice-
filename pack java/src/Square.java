public class Square {
    private int side;

    // Constructor
    public Square(int side) {
        this.side = side;
    }

    // Calculate area
    public int calculateArea() {
        if (side <= 0) {
            return -1;
        }
        return side * side;
    }

    // Calculate perimeter
    public int calculatePerimeter() {
        if (side <= 0) {
            return -1;
        }
        return 4 * side;

    }
}