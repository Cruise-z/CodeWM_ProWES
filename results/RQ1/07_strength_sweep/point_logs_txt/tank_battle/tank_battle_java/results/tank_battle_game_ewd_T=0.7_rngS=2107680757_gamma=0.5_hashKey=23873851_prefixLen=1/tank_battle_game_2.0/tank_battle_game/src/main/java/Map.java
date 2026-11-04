/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries (x, y, width, height)
    private int x;
    private int y;
    private int width;
    private int height;
    
    /**
     * Default constructor for Map.
     * Initializes the map with default boundaries.
     */
    public Map() {
        // Set default map boundaries
        this.x = 0;
        this.y = 0;
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Constructor for Map with custom boundaries.
     * 
     * @param x x coordinate of the top-left corner
     * @param y y coordinate of the top-left corner
     * @param width width of the map
     * @param height height of the map
     */
    public Map(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Gets the map boundaries as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(x, y, width, height);
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        return x >= this.x && x <= this.x + this.width && 
               y >= this.y && y <= this.y + this.height;
    }
    
    /**
     * Gets the x coordinate of the map's left boundary.
     * 
     * @return x coordinate of the left boundary
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the map's top boundary.
     * 
     * @return y coordinate of the top boundary
     */
    public int getY() {
        return y;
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
}