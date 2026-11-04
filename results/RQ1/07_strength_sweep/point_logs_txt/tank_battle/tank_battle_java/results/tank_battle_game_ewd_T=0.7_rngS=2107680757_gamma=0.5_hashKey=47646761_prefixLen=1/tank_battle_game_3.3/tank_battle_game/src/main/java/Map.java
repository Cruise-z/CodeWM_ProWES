/**
 * Map class represents the game map boundaries.
 * It provides information about the map's dimensions and boundaries.
 */
public class Map {
    
    /** The width of the game map */
    private static final int WIDTH = 800;
    
    /** The height of the game map */
    private static final int HEIGHT = 600;
    
    /**
     * Gets the boundaries of the game map.
     * 
     * @return A rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(0, 0, WIDTH, HEIGHT);
    }
}