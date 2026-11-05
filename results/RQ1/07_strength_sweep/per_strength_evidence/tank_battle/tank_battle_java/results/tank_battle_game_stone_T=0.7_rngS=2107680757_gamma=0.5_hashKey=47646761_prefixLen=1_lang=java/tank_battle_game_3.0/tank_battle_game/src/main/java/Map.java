/**
 * Map class represents the game map boundaries.
 * It provides information about the map's dimensions and boundaries.
 */
public class Map {
    
    /** The width of the map */
    private static final int WIDTH = 800;
    
    /** The height of the map */
    private static final int HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return A rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, WIDTH, HEIGHT);
    }
}