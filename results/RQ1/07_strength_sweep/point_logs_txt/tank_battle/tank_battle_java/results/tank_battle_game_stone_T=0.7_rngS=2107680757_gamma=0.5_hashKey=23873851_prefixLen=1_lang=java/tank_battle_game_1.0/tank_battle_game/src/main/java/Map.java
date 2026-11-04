/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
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
     * Gets the boundaries of the map as a rectangle.
     * In a real implementation, this might return a Rectangle object.
     *
     * @return width and height of the map
     */
    public int[] getBoundaries() {
        return new int[]{width, height};
    }
    
    /**
     * Checks if a given position is within map boundaries.
     *
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if position is within boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x <= width && y >= 0 && y <= height;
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
}