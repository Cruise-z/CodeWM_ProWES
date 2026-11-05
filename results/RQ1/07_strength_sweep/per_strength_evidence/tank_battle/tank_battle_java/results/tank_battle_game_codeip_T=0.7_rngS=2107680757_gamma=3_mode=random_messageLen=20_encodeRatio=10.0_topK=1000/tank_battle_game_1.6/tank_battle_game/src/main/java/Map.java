/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game.
 */
public class Map {
    // Map boundaries represented as a rectangle
    private int minX;
    private int minY;
    private int maxX;
    private int maxY;
    
    /**
     * Default constructor for Map class.
     * Initializes map boundaries with default values.
     */
    public Map() {
        // Set default map boundaries
        this.minX = 0;
        this.minY = 0;
        this.maxX = 800;
        this.maxY = 600;
    }
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(minX, minY, maxX - minX, maxY - minY);
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        return x >= minX && x <= maxX && y >= minY && y <= maxY;
    }
    
    /**
     * Checks if a given rectangle intersects with the map boundaries.
     * 
     * @param rect rectangle to check
     * @return true if rectangle intersects with map boundaries, false otherwise
     */
    public boolean intersectsBounds(Rectangle rect) {
        return rect.intersects(getBoundaries());
    }
}