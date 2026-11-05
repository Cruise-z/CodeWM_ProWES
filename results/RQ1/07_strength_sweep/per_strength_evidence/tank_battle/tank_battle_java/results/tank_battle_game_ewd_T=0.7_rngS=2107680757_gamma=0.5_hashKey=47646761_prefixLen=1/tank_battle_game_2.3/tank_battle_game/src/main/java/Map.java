/**
 * Map class represents the game map boundaries.
 * It provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map boundaries (default values)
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
     * Constructor initializes the map with default boundaries.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
    }

    /**
     * Constructor initializes the map with specified boundaries.
     *
     * @param x      X coordinate of the map origin
     * @param y      Y coordinate of the map origin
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
     * 
     * @return Rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(x, y, width, height);
    }

    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x X coordinate of the point
     * @param y Y coordinate of the point
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        return x >= this.x && x <= (this.x + this.width) && 
               y >= this.y && y <= (this.y + this.height);
    }

    /**
     * Gets the width of the map.
     * 
     * @return Map width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the map.
     * 
     * @return Map height
     */
    public int getHeight() {
        return height;
    }

    /**
     * Gets the x coordinate of the map origin.
     * 
     * @return X coordinate of the map origin
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the map origin.
     * 
     * @return Y coordinate of the map origin
     */
    public int getY() {
        return y;
    }
}