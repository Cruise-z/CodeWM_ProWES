/**
 * Map class represents the game map boundaries.
 * This class provides information about the map dimensions
 * which are used to constrain tank and bullet movements.
 */
public class Map {
    // Map dimensions
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(0, 0, WIDTH, HEIGHT);
    }
}