/**
 * Map class represents the game map boundaries.
 * This class provides information about the map dimensions and boundaries.
 */
public class Map {
    // Map boundaries - default values representing a simple rectangular map
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    private static final int DEFAULT_X = 0;
    private static final int DEFAULT_Y = 0;
    
    // Map properties
    private int width;
    private int height;
    private int x;
    private int y;
    
    /**
     * Default constructor initializes the map with default boundaries.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
    }
    
    /**
     * Constructor with custom boundaries.
     *
     * @param x      x coordinate of the map origin
     * @param y      y coordinate of the map origin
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
     * This method is used by collision detection to check if entities are within map bounds.
     *
     * @return a rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(x, y, width, height);
    }
    
    /**
     * Checks if a point is within the map boundaries.
     *
     * @param pointX x coordinate of the point
     * @param pointY y coordinate of the point
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int pointX, int pointY) {
        return getBoundaries().contains(pointX, pointY);
    }
    
    /**
     * Gets the width of the map.
     *
     * @return the width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Gets the x coordinate of the map origin.
     *
     * @return the x coordinate of the map origin
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the map origin.
     *
     * @return the y coordinate of the map origin
     */
    public int getY() {
        return y;
    }
}