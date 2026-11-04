/**
 * Map class represents the game map boundaries.
 * This class provides information about the map dimensions.
 */
public class Map {
    
    // Map dimensions
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map.
     * 
     * @return A rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(0, 0, DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
}