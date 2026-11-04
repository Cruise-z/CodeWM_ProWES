/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game.
 */
public class Map {
    // Map boundaries represented as a rectangle
    private final int width;
    private final int height;
    
    /**
     * Default constructor for Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = 800;  // Default map width
        this.height = 600; // Default map height
    }
    
    /**
     * Gets the boundaries of the map.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, this.width, this.height);
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return x >= boundaries.x && x <= boundaries.x + boundaries.width &&
               y >= boundaries.y && y <= boundaries.y + boundaries.height;
    }
    
    /**
     * Checks if a given bullet is within the map boundaries.
     * 
     * @param bullet the bullet to check
     * @return true if bullet is within boundaries, false otherwise
     */
    public boolean isBulletWithinBoundaries(Bullet bullet) {
        return isWithinBoundaries(bullet.getX(), bullet.getY());
    }
    
    /**
     * Inner class to represent a rectangle boundary.
     */
    public static class Rectangle {
        public final int x;
        public final int y;
        public final int width;
        public final int height;
        
        public Rectangle(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }
    }
}