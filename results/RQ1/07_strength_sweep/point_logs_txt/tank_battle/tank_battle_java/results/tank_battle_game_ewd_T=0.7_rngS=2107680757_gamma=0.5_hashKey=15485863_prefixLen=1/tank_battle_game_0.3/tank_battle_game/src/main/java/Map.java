/**
 * Map class represents the game map boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    
    // Map boundaries
    private java.awt.Rectangle boundaries;
    
    /**
     * Default constructor initializes the map with default dimensions.
     */
    public Map() {
        this.boundaries = new java.awt.Rectangle(0, 0, DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
    
    /**
     * Constructor to initialize the map with custom dimensions.
     * 
     * @param width the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.boundaries = new java.awt.Rectangle(0, 0, width, height);
    }
    
    /**
     * Gets the boundaries of the map.
     * 
     * @return a Rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return boundaries;
    }
}