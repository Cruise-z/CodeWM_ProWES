/**
 * Map class represents the game map boundaries.
 * This class provides information about the map's dimensions
 * and helps in collision detection with map boundaries.
 */
public class Map {
    // Map boundaries constants
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map as a Rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
}