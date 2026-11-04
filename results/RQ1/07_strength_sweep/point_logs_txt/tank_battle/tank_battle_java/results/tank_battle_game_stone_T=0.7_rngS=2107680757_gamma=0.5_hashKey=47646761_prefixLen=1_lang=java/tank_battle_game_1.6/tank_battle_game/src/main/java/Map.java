/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    
    // Map boundaries - default values set to create a playable area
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
     * Constructor for the Map class.
     * Initializes the map with default boundaries.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
    }
    
    /**
     * Constructor for the Map class with custom boundaries.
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
     * 
     * @return Rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(this.x, this.y, this.width, this.height);
    }
    
    /**
     * Checks if a point is within the map boundaries.
     * 
     * @param pointX X coordinate of the point to check
     * @param pointY Y coordinate of the point to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int pointX, int pointY) {
        return getBoundaries().contains(pointX, pointY);
    }
    
    /**
     * Gets the width of the map.
     * 
     * @return Width of the map
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the map.
     * 
     * @return Height of the map
     */
    public int getHeight() {
        return this.height;
    }
    
    /**
     * Gets the x coordinate of the top-left corner of the map.
     * 
     * @return X coordinate of the top-left corner
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the top-left corner of the map.
     * 
     * @return Y coordinate of the top-left corner
     */
    public int getY() {
        return this.y;
    }
}