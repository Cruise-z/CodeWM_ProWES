/**
 * Map class represents the game map boundaries.
 * It provides information about the playable area of the game.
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
     * 
     * @return a rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(MAP_X_MIN, MAP_Y_MIN, MAP_X_MAX, MAP_Y_MAX);
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        return x >= MAP_X_MIN && x <= MAP_X_MAX && y >= MAP_Y_MIN && y <= MAP_Y_MAX;
    }
    
    /**
     * Checks if a given rectangle is fully within the map boundaries.
     * 
     * @param rect the rectangle to check
     * @return true if the rectangle is fully within the map boundaries, false otherwise
     */
    public boolean isRectangleFullyWithinBounds(Rectangle rect) {
        return rect.x >= MAP_X_MIN && 
               rect.x + rect.width <= MAP_X_MAX &&
               rect.y >= MAP_Y_MIN && 
               rect.y + rect.height <= MAP_Y_MAX;
    }
}

// Helper class to represent a rectangle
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