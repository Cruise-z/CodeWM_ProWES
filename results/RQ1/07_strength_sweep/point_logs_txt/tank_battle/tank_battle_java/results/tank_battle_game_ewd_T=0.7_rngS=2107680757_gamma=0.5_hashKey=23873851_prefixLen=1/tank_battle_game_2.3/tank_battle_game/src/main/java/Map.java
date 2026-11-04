/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map dimensions
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    private static final int DEFAULT_X = 0;
    private static final int DEFAULT_Y = 0;

    // Map boundaries
    private int x;
    private int y;
    private int width;
    private int height;

    /**
     * Default constructor for the Map class.
     * Initializes map with default boundaries.
     */
    public Map() {
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }

    /**
     * Constructor for the Map class with custom boundaries.
     *
     * @param x      x coordinate of the top-left corner
     * @param y      y coordinate of the top-left corner
     * @param width  width of the map
     * @param height height of the map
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
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= this.x && x <= (this.x + this.width) && 
               y >= this.y && y <= (this.y + this.height);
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
     * Gets the x coordinate of the top-left corner of the map.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the top-left corner of the map.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
}