/**
 * Map class represents the game map boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Get the boundaries of the map as a rectangle.
     * 
     * @return A rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
}