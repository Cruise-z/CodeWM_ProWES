/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries represented as a rectangle
    private int minX;
    private int minY;
    private int maxX;
    private int maxY;
    
    /**
     * Default constructor initializes the map with default boundaries.
     * The map boundaries are set to a standard game area.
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
     * @return the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(minX, minY, maxX - minX, maxY - minY);
    }
    
    /**
     * Checks if a point is within the map boundaries.
     * 
     * @param x the x-coordinate to check
     * @param y the y-coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        return x >= minX && x <= maxX && y >= minY && y <= maxY;
    }
    
    /**
     * Checks if a rectangle is completely within the map boundaries.
     * 
     * @param rect the rectangle to check
     * @return true if the rectangle is fully within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(Rectangle rect) {
        return rect.getX() >= minX && 
               rect.getX() + rect.getWidth() <= maxX &&
               rect.getY() >= minY && 
               rect.getY() + rect.getHeight() <= maxY;
    }
}