/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries
    private int width;
    private int height;
    
    // Default map dimensions
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    
    /**
     * Constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor for the Map class with custom dimensions.
     *
     * @param width  map width
     * @param height map height
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Get the width of the map.
     *
     * @return map width
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Get the height of the map.
     *
     * @return map height
     */
    public int getHeight() {
        return this.height;
    }
    
    /**
     * Check if a point is within the map boundaries.
     *
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x <= this.width && y >= 0 && y <= this.height;
    }
}