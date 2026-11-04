/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries represented as a rectangle
    private int width;
    private int height;
    
    /**
     * Default constructor for Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        // Set default map dimensions
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Constructor for Map class with custom dimensions.
     * 
     * @param width Width of the map
     * @param height Height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Gets the width of the map.
     * 
     * @return Width of the map
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the map.
     * 
     * @return Height of the map
     */
    public int getHeight() {
        return this.height;
    }
    
    /**
     * Checks if a given position is within the map boundaries.
     * 
     * @param x X coordinate to check
     * @param y Y coordinate to check
     * @return true if position is within boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x < this.width && y >= 0 && y < this.height;
    }
    
    /**
     * Gets the boundaries of the map as a rectangle-like structure.
     * 
     * @return An array containing [x, y, width, height] of the map
     */
    public int[] getBoundaries() {
        return new int[]{0, 0, this.width, this.height};
    }
}