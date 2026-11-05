/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    // Map boundaries
    private int minX;
    private int minY;
    private int maxX;
    private int maxY;

    /**
     * Constructor for the Map class.
     * Initializes the map boundaries based on the default dimensions.
     */
    public Map() {
        this.minX = 0;
        this.minY = 0;
        this.maxX = MAP_WIDTH;
        this.maxY = MAP_HEIGHT;
    }

    /**
     * Gets the boundaries of the map as a rectangle.
     * This method returns the playable area of the map.
     *
     * @return a Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(minX, minY, maxX - minX, maxY - minY);
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     *
     * @param x the x-coordinate to check
     * @param y the y-coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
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