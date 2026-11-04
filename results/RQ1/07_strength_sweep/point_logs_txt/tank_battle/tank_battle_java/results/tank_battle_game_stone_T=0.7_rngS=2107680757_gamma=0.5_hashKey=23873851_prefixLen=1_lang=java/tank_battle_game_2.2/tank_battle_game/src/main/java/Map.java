/**
 * Map class represents the game map and its boundaries.
 * This class provides information about the playable area.
 */
public class Map {
    // Map boundaries (default values)
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    private static final int DEFAULT_X = 0;
    private static final int DEFAULT_Y = 0;
    
    // Map dimensions
    private int width;
    private int height;
    private int x;
    private int y;
    
    /**
     * Default constructor for Map class.
     * Initializes the map with default boundaries.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
    }
    
    /**
     * Constructor for Map class with custom dimensions.
     * 
     * @param width the width of the map
     * @param height the height of the map
     * @param x the x coordinate of the map origin
     * @param y the y coordinate of the map origin
     */
    public Map(int width, int height, int x, int y) {
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
    }
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(this.x, this.y, this.width, this.height);
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= this.x && x <= (this.x + this.width) && 
               y >= this.y && y <= (this.y + this.height);
    }
    
    /**
     * Gets the width of the map.
     * 
     * @return the width of the map
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the map.
     * 
     * @return the height of the map
     */
    public int getHeight() {
        return this.height;
    }
    
    /**
     * Gets the x coordinate of the map origin.
     * 
     * @return the x coordinate of the map origin
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the map origin.
     * 
     * @return the y coordinate of the map origin
     */
    public int getY() {
        return this.y;
    }
}