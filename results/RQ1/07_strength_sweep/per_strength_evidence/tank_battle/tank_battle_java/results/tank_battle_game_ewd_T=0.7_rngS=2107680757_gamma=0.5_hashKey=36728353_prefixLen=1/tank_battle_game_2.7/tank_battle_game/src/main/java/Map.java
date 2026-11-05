/**
 * Map class represents the game map with boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    /** The width of the map */
    private static final int WIDTH = 800;
    
    /** The height of the map */
    private static final int HEIGHT = 600;
    
    /** The x coordinate of the map's left boundary */
    private static final int LEFT_BOUNDARY = 0;
    
    /** The y coordinate of the map's top boundary */
    private static final int TOP_BOUNDARY = 0;
    
    /** The x coordinate of the map's right boundary */
    private static final int RIGHT_BOUNDARY = WIDTH;
    
    /** The y coordinate of the map's bottom boundary */
    private static final int BOTTOM_BOUNDARY = HEIGHT;

    /**
     * Gets the boundaries of the map as a rectangle.
     * This method returns the rectangular boundaries of the game map.
     *
     * @return a Rectangle object representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(LEFT_BOUNDARY, TOP_BOUNDARY, WIDTH, HEIGHT);
    }
}