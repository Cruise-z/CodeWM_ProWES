/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    // Map boundaries represented as a rectangle
    private Rectangle boundaries;

    /**
     * Constructor initializes the map boundaries.
     */
    public Map() {
        this.boundaries = new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }

    /**
     * Gets the boundaries of the map.
     *
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return boundaries;
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     *
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        return boundaries.contains(x, y);
    }
    
    /**
     * Checks if a given rectangle intersects with the map boundaries.
     *
     * @param rect rectangle to check
     * @return true if rectangle intersects with boundaries, false otherwise
     */
    public boolean intersectsBoundaries(Rectangle rect) {
        return boundaries.intersects(rect);
    }
}