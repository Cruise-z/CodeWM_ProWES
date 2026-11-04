/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries
    private int minX;
    private int minY;
    private int maxX;
    private int maxY;
    
    /**
     * Default constructor for the Map class.
     * Initializes map boundaries with default values.
     */
    public Map() {
        this.minX = 0;
        this.minY = 0;
        this.maxX = 800;
        this.maxY = 600;
    }
    
    /**
     * Gets the map boundaries as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(minX, minY, maxX - minX, maxY - minY);
    }
    
    /**
     * Checks if a point is within the map boundaries.
     * 
     * @param x X coordinate to check
     * @param y Y coordinate to check
     * @return true if point is within boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        return x >= minX && x <= maxX && y >= minY && y <= maxY;
    }
    
    /**
     * Checks if a rectangle is completely within the map boundaries.
     * 
     * @param rect Rectangle to check
     * @return true if rectangle is fully within boundaries, false otherwise
     */
    public boolean isRectangleWithinBounds(Rectangle rect) {
        return rect.getX() >= minX && 
               rect.getY() >= minY && 
               rect.getX() + rect.getWidth() <= maxX && 
               rect.getY() + rect.getHeight() <= maxY;
    }
}