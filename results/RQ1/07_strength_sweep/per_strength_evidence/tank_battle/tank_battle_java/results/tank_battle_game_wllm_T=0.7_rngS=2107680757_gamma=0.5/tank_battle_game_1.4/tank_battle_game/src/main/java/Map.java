/**
 * Map class represents the game map boundaries.
 * This class provides information about the playable area of the game.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with default boundaries.
     */
    public Map() {
        // Map is initialized with default dimensions
    }
    
    /**
     * Gets the boundaries of the map as a Rectangle.
     * 
     * @return A Rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
}