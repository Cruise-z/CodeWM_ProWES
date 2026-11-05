/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map dimensions
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return a rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, WIDTH, HEIGHT);
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return boundaries.contains(x, y);
    }
    
    /**
     * Checks if a given rectangle intersects with the map boundaries.
     * 
     * @param rect the rectangle to check
     * @return true if the rectangle intersects with the map boundaries, false otherwise
     */
    public boolean intersectsBounds(Rectangle rect) {
        Rectangle boundaries = getBoundaries();
        return boundaries.intersects(rect);
    }
    
    /**
     * Gets the width of the map.
     * 
     * @return the width of the map
     */
    public static int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the map.
     * 
     * @return the height of the map
     */
    public static int getHeight() {
        return HEIGHT;
    }
}