/**
 * Map class represents the game map and its boundaries.
 * This class provides information about the playable area of the game.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    // Map boundaries represented as a rectangle
    private final Rectangle boundaries;

    /**
     * Constructor initializes the map with default boundaries.
     */
    public Map() {
        this.boundaries = new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }

    /**
     * Gets the boundaries of the map as a Rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return this.boundaries;
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @return true if the point is within boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return boundaries.contains(x, y);
    }
    
    /**
     * Checks if a given rectangle intersects with the map boundaries.
     * 
     * @param rect the rectangle to check
     * @return true if the rectangle intersects with boundaries, false otherwise
     */
    public boolean intersectsBounds(Rectangle rect) {
        return boundaries.intersects(rect);
    }
}