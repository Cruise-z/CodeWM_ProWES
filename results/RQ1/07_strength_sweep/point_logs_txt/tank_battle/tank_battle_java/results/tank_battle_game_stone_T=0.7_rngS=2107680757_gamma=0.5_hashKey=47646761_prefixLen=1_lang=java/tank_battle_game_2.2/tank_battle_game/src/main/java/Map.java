/**
 * Map class represents the game map boundaries.
 * It provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map boundaries - default values
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    private static final int DEFAULT_X = 0;
    private static final int DEFAULT_Y = 0;

    // Map properties
    private final int width;
    private final int height;
    private final int x;
    private final int y;

    /**
     * Constructor to initialize the map with default boundaries.
     */
    public Map() {
        this(DEFAULT_X, DEFAULT_Y, DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }

    /**
     * Constructor to initialize the map with specified boundaries.
     *
     * @param x      X-coordinate of the top-left corner of the map
     * @param y      Y-coordinate of the top-left corner of the map
     * @param width  Width of the map
     * @param height Height of the map
     */
    public Map(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    /**
     * Gets the boundaries of the map as a rectangle.
     * This method returns the map's dimensions and position.
     *
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(x, y, width, height);
    }

    /**
     * Checks if a given point is within the map boundaries.
     *
     * @param x X-coordinate of the point
     * @param y Y-coordinate of the point
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= this.x && x <= (this.x + this.width) && 
               y >= this.y && y <= (this.y + this.height);
    }

    /**
     * Checks if a given rectangle is completely within the map boundaries.
     *
     * @param rect Rectangle to check
     * @return true if the rectangle is fully within the map boundaries, false otherwise
     */
    public boolean isRectangleInBounds(Rectangle rect) {
        return rect.getX() >= this.x && 
               rect.getX() + rect.getWidth() <= this.x + this.width &&
               rect.getY() >= this.y && 
               rect.getY() + rect.getHeight() <= this.y + this.height;
    }
}