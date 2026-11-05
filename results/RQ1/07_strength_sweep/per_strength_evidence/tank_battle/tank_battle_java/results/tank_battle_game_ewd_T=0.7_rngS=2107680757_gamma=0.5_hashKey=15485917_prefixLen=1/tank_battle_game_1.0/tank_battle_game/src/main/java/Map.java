/**
 * Map class represents the game map boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map boundaries
    private int width;
    private int height;
    
    /**
     * Default constructor initializes the map with default dimensions.
     */
    public Map() {
        // Set default map dimensions
        this.width = 800;
        this.height = 600;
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
     * Checks if a given point is within the map boundaries.
     *
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x <= width && y >= 0 && y <= height;
    }
}