/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game.
 */
public class Map {
    
    // Map boundaries represented as a rectangle
    private final int width;
    private final int height;
    
    /**
     * Constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        // Default map size
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Gets the width of the map.
     * 
     * @return map width
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the map.
     * 
     * @return map height
     */
    public int getHeight() {
        return this.height;
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x x-coordinate to check
     * @param y y-coordinate to check
     * @return true if point is within boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x <= this.width && y >= 0 && y <= this.height;
    }
}