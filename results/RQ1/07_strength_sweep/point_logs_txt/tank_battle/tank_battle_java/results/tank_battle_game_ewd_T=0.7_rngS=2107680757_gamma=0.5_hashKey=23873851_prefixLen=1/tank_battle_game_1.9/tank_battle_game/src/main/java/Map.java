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
     * @return true if point is within map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return x >= boundaries.x && x <= boundaries.x + boundaries.width &&
               y >= boundaries.y && y <= boundaries.y + boundaries.height;
    }
    
    /**
     * Checks if a given rectangle intersects with the map boundaries.
     * 
     * @param rect rectangle to check
     * @return true if rectangle intersects with map boundaries, false otherwise
     */
    public boolean intersectsBounds(Rectangle rect) {
        Rectangle boundaries = getBoundaries();
        return rect.intersects(boundaries);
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
    
    public boolean intersects(Rectangle other) {
        return this.x < other.x + other.width &&
               this.x + this.width > other.x &&
               this.y < other.y + other.height &&
               this.y + this.height > other.y;
    }
}