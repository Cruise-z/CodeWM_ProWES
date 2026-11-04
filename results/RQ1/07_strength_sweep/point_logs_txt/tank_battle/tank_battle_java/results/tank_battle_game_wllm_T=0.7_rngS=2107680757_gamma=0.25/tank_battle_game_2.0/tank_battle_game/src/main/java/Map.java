/**
 * Map class represents the game map boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Get the boundaries of the map as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
    
    /**
     * Check if a point is within the map boundaries.
     * 
     * @param x X-coordinate of the point
     * @param y Y-coordinate of the point
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return boundaries.contains(x, y);
    }
    
    /**
     * Check if a rectangle is completely within the map boundaries.
     * 
     * @param rect Rectangle to check
     * @return true if the rectangle is completely within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(Rectangle rect) {
        Rectangle boundaries = getBoundaries();
        return boundaries.contains(rect);
    }
}