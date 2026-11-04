/**
 * Map class represents the game map boundaries.
 * It provides information about the map dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    // Map boundaries
    private static final int LEFT_BOUNDARY = 0;
    private static final int RIGHT_BOUNDARY = MAP_WIDTH;
    private static final int TOP_BOUNDARY = 0;
    private static final int BOTTOM_BOUNDARY = MAP_HEIGHT;

    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return a Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(LEFT_BOUNDARY, TOP_BOUNDARY, 
                           RIGHT_BOUNDARY - LEFT_BOUNDARY, 
                           BOTTOM_BOUNDARY - TOP_BOUNDARY);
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
     * Checks if a given rectangle intersects with the map boundaries.
     * 
     * @param rect the rectangle to check
     * @return true if the rectangle intersects with the map boundaries, false otherwise
     */
    public boolean intersectsBoundaries(Rectangle rect) {
        Rectangle mapBounds = getBoundaries();
        return mapBounds.intersects(rect);
    }
}