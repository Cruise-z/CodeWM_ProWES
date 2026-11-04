/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries represented as width and height
    private int width;
    private int height;
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with default boundaries.
     */
    public Map() {
        this.width = 800;
        this.height = 600;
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
     * Checks if a given point is within the map boundaries.
     * 
     * @param x X coordinate to check
     * @param y Y coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x <= this.width && y >= 0 && y <= this.height;
    }
}