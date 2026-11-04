/**
 * Map class represents the game map boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map boundaries
    private int width;
    private int height;
    
    /**
     * Default constructor for Map class.
     * Initializes map with default dimensions.
     */
    public Map() {
        this.width = 800;  // Default map width
        this.height = 600; // Default map height
    }
    
    /**
     * Constructor for Map class with custom dimensions.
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
        return width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return map height
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Checks if a given position is within the map boundaries.
     *
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if position is within boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x <= width && y >= 0 && y <= height;
    }
}