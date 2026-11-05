/**
 * Map class represents the game map boundaries.
 * It provides information about the map dimensions and boundaries.
 */
public class Map {
    // Map boundaries represented as a rectangle
    private int width;
    private int height;
    
    /**
     * Default constructor initializes map with default dimensions.
     */
    public Map() {
        // Set default map dimensions
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Constructor with custom dimensions.
     * 
     * @param width map width
     * @param height map height
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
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
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x <= this.width && y >= 0 && y <= this.height;
    }
}