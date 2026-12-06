/**
 * Represents a rectangle with a width and height.
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Constructs a new Rectangle with the given width and height.
     *
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     */
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Returns the area of this rectangle.
     *
     * @return the area (width * height)
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales this rectangle's dimensions by the given factor.
     *
     * @param factor the scaling factor to apply
     */
    public void scale(double factor) {
        width *= factor;
        height *= factor;
    }

    /**
     * Returns whether this rectangle is a square.
     *
     * @return true if width equals height, false otherwise
     */
    public boolean isSquare() {
        if (width == height) {
            return true;
        } else {
            return false;
        }
    }
}