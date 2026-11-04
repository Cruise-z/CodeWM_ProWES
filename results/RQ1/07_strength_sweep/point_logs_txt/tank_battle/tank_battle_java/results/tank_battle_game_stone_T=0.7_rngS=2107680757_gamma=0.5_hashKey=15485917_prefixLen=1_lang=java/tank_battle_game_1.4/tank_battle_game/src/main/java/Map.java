/**
 * Map class represents the game map boundaries.
 * This class provides information about the playable area of the game.
 */
public class Map {
    // Map boundaries represented as a rectangle
    private int minX;
    private int minY;
    private int width;
    private int height;
    
    /**
     * Default constructor initializes the map with default boundaries.
     * The map is 800x600 pixels by default.
     */
    public Map() {
        this.minX = 0;
        this.minY = 0;
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Constructor that allows customizing the map boundaries.
     *
     * @param minX minimum x coordinate of the map
     * @param minY minimum y coordinate of the map
     * @param width width of the map
     * @param height height of the map
     */
    public Map(int minX, int minY, int width, int height) {
        this.minX = minX;
        this.minY = minY;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * The rectangle represents the playable area of the game.
     *
     * @return a rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(minX, minY, width, height);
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
     * Gets the width of the map.
     *
     * @return width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return height of the map
     */
    public int getHeight() {
        return height;
    }
}