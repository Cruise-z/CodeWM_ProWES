/**
 * Map class represents the game map with boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    /** The width of the map */
    private static final int WIDTH = 800;
    
    /** The height of the map */
    private static final int HEIGHT = 600;

    /**
     * Gets the boundaries of the map.
     * 
     * @return the boundaries of the map as a rectangle
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, WIDTH, HEIGHT);
    }

    /**
     * Checks if a point is within the map boundaries.
     * 
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return x >= boundaries.x && 
               x <= boundaries.x + boundaries.width &&
               y >= boundaries.y && 
               y <= boundaries.y + boundaries.height;
    }

    /**
     * Checks if a given rectangle is fully within the map boundaries.
     * 
     * @param rect the rectangle to check
     * @return true if the rectangle is fully within the map boundaries, false otherwise
     */
    public boolean isRectangleWithinBoundaries(Rectangle rect) {
        Rectangle boundaries = getBoundaries();
        return rect.x >= boundaries.x && 
               rect.x + rect.width <= boundaries.x + boundaries.width &&
               rect.y >= boundaries.y && 
               rect.y + rect.height <= boundaries.y + boundaries.height;
    }
}