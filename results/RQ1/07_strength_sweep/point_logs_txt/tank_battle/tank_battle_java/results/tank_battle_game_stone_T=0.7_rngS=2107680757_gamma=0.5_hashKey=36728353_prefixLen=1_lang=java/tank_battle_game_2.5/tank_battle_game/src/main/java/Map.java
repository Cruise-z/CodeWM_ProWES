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
     * The rectangle defines the playable area of the map.
     *
     * @return a Rectangle object representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(LEFT_BOUNDARY, TOP_BOUNDARY, WIDTH, HEIGHT);
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     *
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        return x >= LEFT_BOUNDARY && x <= RIGHT_BOUNDARY && 
               y >= TOP_BOUNDARY && y <= BOTTOM_BOUNDARY;
    }
    
    /**
     * Checks if a given rectangle is completely within the map boundaries.
     *
     * @param rect the rectangle to check
     * @return true if the rectangle is fully within the map boundaries, false otherwise
     */
    public boolean isRectangleWithinBoundaries(Rectangle rect) {
        return rect.getX() >= LEFT_BOUNDARY && 
               rect.getX() + rect.getWidth() <= RIGHT_BOUNDARY &&
               rect.getY() >= TOP_BOUNDARY && 
               rect.getY() + rect.getHeight() <= BOTTOM_BOUNDARY;
    }
}