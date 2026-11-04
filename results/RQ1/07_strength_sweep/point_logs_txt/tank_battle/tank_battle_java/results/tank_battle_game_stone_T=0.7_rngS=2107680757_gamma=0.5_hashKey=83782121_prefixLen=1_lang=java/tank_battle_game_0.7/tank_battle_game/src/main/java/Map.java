/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within map boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return boundaries.contains(x, y);
    }
    
    /**
     * Checks if a given rectangle is fully within the map boundaries.
     * 
     * @param rect rectangle to check
     * @return true if rectangle is fully within map boundaries, false otherwise
     */
    public boolean isFullyWithinBounds(Rectangle rect) {
        Rectangle boundaries = getBoundaries();
        return boundaries.contains(rect);
    }
    
    /**
     * Checks if a given rectangle intersects with the map boundaries.
     * 
     * @param rect rectangle to check
     * @return true if rectangle intersects with map boundaries, false otherwise
     */
    public boolean intersectsBounds(Rectangle rect) {
        Rectangle boundaries = getBoundaries();
        return boundaries.intersects(rect);
    }
}