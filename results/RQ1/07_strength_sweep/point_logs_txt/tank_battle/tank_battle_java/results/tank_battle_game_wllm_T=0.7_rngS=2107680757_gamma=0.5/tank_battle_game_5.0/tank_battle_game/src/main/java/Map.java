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
    
    // Constants
    private static final int DEFAULT_MIN_X = 0;
    private static final int DEFAULT_MIN_Y = 0;
    private static final int DEFAULT_MAX_X = 800;
    private static final int DEFAULT_MAX_Y = 600;

    /**
     * Default constructor that initializes the map with default boundaries.
     */
    public Map() {
        this.minX = DEFAULT_MIN_X;
        this.minY = DEFAULT_MIN_Y;
        this.maxX = DEFAULT_MAX_X;
        this.maxY = DEFAULT_MAX_Y;
    }

    /**
     * Constructor that allows customizing map boundaries.
     * 
     * @param minX minimum x coordinate
     * @param minY minimum y coordinate
     * @param maxX maximum x coordinate
     * @param maxY maximum y coordinate
     */
    public Map(int minX, int minY, int maxX, int maxY) {
        this.minX = minX;
        this.minY = minY;
        this.maxX = maxX;
        this.maxY = maxY;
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
     * Checks if a point is within the map boundaries.
     * 
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if the point is within boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        return x >= minX && x <= maxX && y >= minY && y <= maxY;
    }
    
    /**
     * Gets the minimum x coordinate of the map.
     * 
     * @return minimum x coordinate
     */
    public int getMinX() {
        return minX;
    }
    
    /**
     * Gets the minimum y coordinate of the map.
     * 
     * @return minimum y coordinate
     */
    public int getMinY() {
        return minY;
    }
    
    /**
     * Gets the maximum x coordinate of the map.
     * 
     * @return maximum x coordinate
     */
    public int getMaxX() {
        return maxX;
    }
    
    /**
     * Gets the maximum y coordinate of the map.
     * 
     * @return maximum y coordinate
     */
    public int getMaxY() {
        return maxY;
    }
}