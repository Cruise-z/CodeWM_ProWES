/**
 * Map class represents the game map boundaries.
 * It provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map boundaries (default values)
    private int width;
    private int height;
    
    /**
     * Default constructor initializes map with default boundaries.
     */
    public Map() {
        // Set default map dimensions
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Constructor to create a map with specified dimensions.
     *
     * @param width map width
     * @param height map height
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Gets the map's width.
     *
     * @return map width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the map's height.
     *
     * @return map height
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Checks if a point is within the map boundaries.
     *
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        return x >= 0 && x <= width && y >= 0 && y <= height;
    }
}