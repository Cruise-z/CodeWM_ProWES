/**
 * Map class represents the game map and its boundaries.
 * This class provides information about the playable area of the game.
 */
public class Map {
    // Map boundaries
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    private static final int DEFAULT_X = 0;
    private static final int DEFAULT_Y = 0;

    // Map dimensions
    private final int width;
    private final int height;
    private final int x;
    private final int y;

    /**
     * Default constructor for Map class.
     * Initializes the map with default boundaries.
     */
    public Map() {
        this(DEFAULT_X, DEFAULT_Y, DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }

    /**
     * Constructor for Map class with specified boundaries.
     *
     * @param x      X coordinate of the top-left corner of the map
     * @param y      Y coordinate of the top-left corner of the map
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
     * This method returns the playable area of the map.
     *
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(x, y, width, height);
    }

    /**
     * Checks if a given point is within the map boundaries.
     *
     * @param x X coordinate of the point
     * @param y Y coordinate of the point
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        return x >= this.x && x <= this.x + this.width && 
               y >= this.y && y <= this.y + this.height;
    }

    /**
     * Gets the width of the map.
     *
     * @return width of the map
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the map.
     *
     * @return height of the map
     */
    public int getHeight() {
        return height;
    }

    /**
     * Gets the X coordinate of the top-left corner of the map.
     *
     * @return X coordinate of the top-left corner
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the Y coordinate of the top-left corner of the map.
     *
     * @return Y coordinate of the top-left corner
     */
    public int getY() {
        return y;
    }
}