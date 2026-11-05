/**
 * Map class represents the game map boundaries.
 * This class provides information about the map dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * The boundaries define the playable area of the game.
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
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return boundaries.contains(x, y);
    }
    
    /**
     * Checks if a given rectangle intersects with the map boundaries.
     *
     * @param rect rectangle to check
     * @return true if the rectangle intersects with the map boundaries, false otherwise
     */
    public boolean intersectsBoundaries(Rectangle rect) {
        Rectangle boundaries = getBoundaries();
        return boundaries.intersects(rect);
    }
}