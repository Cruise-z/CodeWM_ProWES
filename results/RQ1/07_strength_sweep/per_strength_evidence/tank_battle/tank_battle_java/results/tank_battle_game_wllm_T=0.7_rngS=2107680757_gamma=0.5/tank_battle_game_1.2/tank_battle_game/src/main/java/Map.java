/**
 * Map class represents the game map boundaries.
 * This class provides information about the playable area of the game.
 */
public class Map {
    // Map boundaries
    private int width;
    private int height;
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        // Set default map dimensions
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Gets the boundaries of the map as a Rectangle.
     * 
     * @return A Rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        // Return a rectangle representing the map boundaries
        return new java.awt.Rectangle(0, 0, width, height);
    }
}