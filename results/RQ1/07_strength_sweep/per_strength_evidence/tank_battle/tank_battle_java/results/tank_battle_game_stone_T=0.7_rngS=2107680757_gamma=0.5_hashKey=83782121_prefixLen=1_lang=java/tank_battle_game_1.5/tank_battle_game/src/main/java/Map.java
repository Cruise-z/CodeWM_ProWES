/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries represented as a rectangle
    private static final int DEFAULT_WIDTH = 1000;
    private static final int DEFAULT_HEIGHT = 1000;
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(0, 0, DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
}