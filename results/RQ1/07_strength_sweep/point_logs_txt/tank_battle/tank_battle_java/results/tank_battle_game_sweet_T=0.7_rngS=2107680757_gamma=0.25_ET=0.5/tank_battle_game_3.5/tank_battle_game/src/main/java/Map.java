/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries
    private int width;
    private int height;
    
    // Map constants
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    
    /**
     * Constructor initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor initializes the map with specified dimensions.
     * 
     * @param width The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Get the width of the map.
     * 
     * @return The width of the map
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Get the height of the map.
     * 
     * @return The height of the map
     */
    public int getHeight() {
        return this.height;
    }
    
    /**
     * Check if a given point is within the map boundaries.
     * 
     * @param x The x coordinate to check
     * @param y The y coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x <= this.width && y >= 0 && y <= this.height;
    }
}