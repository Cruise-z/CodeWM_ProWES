/**
 * Map class represents the game map boundaries.
 * This class provides information about the map dimensions.
 */
public class Map {
    // Map dimensions
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    /**
     * Gets the boundaries of the map.
     * 
     * @return a Rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(0, 0, WIDTH, HEIGHT);
    }
}