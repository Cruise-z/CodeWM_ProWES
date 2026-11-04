/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries represented as a rectangle
    private final int width;
    private final int height;
    
    /**
     * Default constructor for Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = 800;  // Default width
        this.height = 600; // Default height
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