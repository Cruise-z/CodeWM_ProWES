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
     * Returns a rectangle representing the map's playable area.
     *
     * @return Rectangle representing map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
    
    /**
     * Checks if a point is within the map boundaries.
     *
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within map boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return x >= boundaries.x && 
               x <= boundaries.x + boundaries.width &&
               y >= boundaries.y && 
               y <= boundaries.y + boundaries.height;
    }
    
    /**
     * Checks if a rectangle is within the map boundaries.
     *
     * @param rect rectangle to check
     * @return true if rectangle is within map boundaries, false otherwise
     */
    public boolean isWithinBoundaries(Rectangle rect) {
        Rectangle boundaries = getBoundaries();
        return rect.x >= boundaries.x && 
               rect.x + rect.width <= boundaries.x + boundaries.width &&
               rect.y >= boundaries.y && 
               rect.y + rect.height <= boundaries.y + boundaries.height;
    }
}

/**
 * Rectangle class to represent rectangular areas.
 * This is a simple implementation for boundary checking.
 */
class Rectangle {
    public int x;
    public int y;
    public int width;
    public int height;
    
    public Rectangle(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
}