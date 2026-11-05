/**
 * Map class represents the game map boundaries.
 * It provides information about the map dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    // Map boundaries
    private static final int BORDER_WIDTH = 10;

    /**
     * Gets the boundaries of the map as a rectangle.
     * The boundaries define the playable area of the map.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        // Return the boundaries as a rectangle with padding for borders
        return new Rectangle(BORDER_WIDTH, BORDER_WIDTH, 
                           MAP_WIDTH - 2 * BORDER_WIDTH, 
                           MAP_HEIGHT - 2 * BORDER_WIDTH);
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return boundaries.contains(x, y);
    }
    
    /**
     * Checks if a given rectangle intersects with the map boundaries.
     * 
     * @param rect rectangle to check
     * @return true if rectangle intersects with boundaries, false otherwise
     */
    public boolean intersectsBoundaries(Rectangle rect) {
        Rectangle boundaries = getBoundaries();
        return boundaries.intersects(rect);
    }
}