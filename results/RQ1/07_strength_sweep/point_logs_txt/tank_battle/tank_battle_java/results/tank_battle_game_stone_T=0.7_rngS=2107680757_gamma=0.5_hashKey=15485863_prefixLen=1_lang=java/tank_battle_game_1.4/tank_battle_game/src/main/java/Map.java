/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game.
 */
public class Map {
    
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map.
     * 
     * @return the map boundaries as a Rectangle
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
    
    /**
     * Checks if a point is within the map boundaries.
     * 
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return x >= boundaries.x && x <= boundaries.x + boundaries.width &&
               y >= boundaries.y && y <= boundaries.y + boundaries.height;
    }
    
    /**
     * Checks if a rectangle is completely within the map boundaries.
     * 
     * @param rect the rectangle to check
     * @return true if the rectangle is completely within the map boundaries, false otherwise
     */
    public boolean isRectangleWithinBounds(Rectangle rect) {
        Rectangle boundaries = getBoundaries();
        return rect.x >= boundaries.x && 
               rect.x + rect.width <= boundaries.x + boundaries.width &&
               rect.y >= boundaries.y && 
               rect.y + rect.height <= boundaries.y + boundaries.height;
    }
}