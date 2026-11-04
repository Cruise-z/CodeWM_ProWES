/**
 * Map class represents the game map boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    // Map boundaries represented as a rectangle
    private static final int MAP_X_MIN = 0;
    private static final int MAP_Y_MIN = 0;
    private static final int MAP_X_MAX = MAP_WIDTH;
    private static final int MAP_Y_MAX = MAP_HEIGHT;

    /**
     * Gets the boundaries of the map as a rectangle.
     * The rectangle defines the minimum and maximum coordinates of the map.
     *
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(MAP_X_MIN, MAP_Y_MIN, MAP_X_MAX, MAP_Y_MAX);
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     *
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        return x >= MAP_X_MIN && x <= MAP_X_MAX && y >= MAP_Y_MIN && y <= MAP_Y_MAX;
    }
    
    /**
     * Checks if a given rectangle intersects with the map boundaries.
     *
     * @param rect rectangle to check
     * @return true if the rectangle intersects with the map boundaries, false otherwise
     */
    public boolean intersectsBoundaries(Rectangle rect) {
        Rectangle mapBounds = getBoundaries();
        return rect.intersects(mapBounds);
    }
}