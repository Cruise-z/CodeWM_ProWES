/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries represented as a rectangle
    private int x;
    private int y;
    private int width;
    private int height;
    
    /**
     * Default constructor initializes the map with default boundaries.
     * The map is set to a standard size of 800x600 pixels starting at origin (0, 0).
     */
    public Map() {
        this.x = 0;
        this.y = 0;
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Constructor to initialize the map with custom boundaries.
     * 
     * @param x the x-coordinate of the top-left corner of the map
     * @param y the y-coordinate of the top-left corner of the map
     * @param width the width of the map
     * @param height the height of the map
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
     * @return a rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(x, y, width, height);
    }
    
    /**
     * Gets the x-coordinate of the top-left corner of the map.
     * 
     * @return the x-coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y-coordinate of the top-left corner of the map.
     * 
     * @return the y-coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the map.
     * 
     * @return the width
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the map.
     * 
     * @return the height
     */
    public int getHeight() {
        return this.height;
    }
}