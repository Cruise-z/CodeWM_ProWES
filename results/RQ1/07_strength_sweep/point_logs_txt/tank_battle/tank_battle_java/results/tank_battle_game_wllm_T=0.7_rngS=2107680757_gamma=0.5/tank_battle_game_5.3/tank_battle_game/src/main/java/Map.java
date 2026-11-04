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
     * @param minX Minimum X coordinate of the map
     * @param minY Minimum Y coordinate of the map
     * @param maxX Maximum X coordinate of the map
     * @param maxY Maximum Y coordinate of the map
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
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(minX, minY, maxX - minX, maxY - minY);
    }

    /**
     * Checks if a point is within the map boundaries.
     * 
     * @param x X-coordinate of the point
     * @param y Y-coordinate of the point
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        return x >= minX && x <= maxX && y >= minY && y <= maxY;
    }

    /**
     * Gets the minimum X coordinate of the map.
     * 
     * @return Minimum X coordinate
     */
    public int getMinX() {
        return minX;
    }

    /**
     * Gets the minimum Y coordinate of the map.
     * 
     * @return Minimum Y coordinate
     */
    public int getMinY() {
        return minY;
    }

    /**
     * Gets the maximum X coordinate of the map.
     * 
     * @return Maximum X coordinate
     */
    public int getMaxX() {
        return maxX;
    }

    /**
     * Gets the maximum Y coordinate of the map.
     * 
     * @return Maximum Y coordinate
     */
    public int getMaxY() {
        return maxY;
    }
}