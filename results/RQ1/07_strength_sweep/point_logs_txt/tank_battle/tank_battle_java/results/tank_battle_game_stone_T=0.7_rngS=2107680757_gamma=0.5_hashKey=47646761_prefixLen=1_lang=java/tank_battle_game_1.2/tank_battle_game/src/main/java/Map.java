/**
 * Map class represents the game map boundaries.
 * It provides information about the map dimensions.
 */
public class Map {
    
    // Map dimensions
    private int width;
    private int height;
    
    /**
     * Constructor initializes the map with default dimensions.
     */
    public Map() {
        // Set default map dimensions
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(0, 0, this.width, this.height);
    }
}