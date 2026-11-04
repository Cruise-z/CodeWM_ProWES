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
     * Constructor initializes the map boundaries.
     * Sets default boundaries for a standard game map.
     */
    public Map() {
        // Set default map boundaries
        this.minX = 0;
        this.minY = 0;
        this.maxX = 800;  // Default width
        this.maxY = 600;  // Default height
    }
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return a rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(minX, minY, maxX - minX, maxY - minY);
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x the x-coordinate to check
     * @param y the y-coordinate to check
     * @return true if the point is within boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        return x >= minX && x <= maxX && y >= minY && y <= maxY;
    }
    
    /**
     * Gets the minimum x-coordinate of the map.
     * 
     * @return the minimum x-coordinate
     */
    public int getMinX() {
        return minX;
    }
    
    /**
     * Gets the minimum y-coordinate of the map.
     * 
     * @return the minimum y-coordinate
     */
    public int getMinY() {
        return minY;
    }
    
    /**
     * Gets the maximum x-coordinate of the map.
     * 
     * @return the maximum x-coordinate
     */
    public int getMaxX() {
        return maxX;
    }
    
    /**
     * Gets the maximum y-coordinate of the map.
     * 
     * @return the maximum y-coordinate
     */
    public int getMaxY() {
        return maxY;
    }
}