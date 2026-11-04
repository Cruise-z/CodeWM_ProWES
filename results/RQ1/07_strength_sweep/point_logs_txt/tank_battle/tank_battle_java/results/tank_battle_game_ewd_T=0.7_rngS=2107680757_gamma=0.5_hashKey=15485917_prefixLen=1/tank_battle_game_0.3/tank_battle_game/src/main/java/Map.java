/**
 * Map class represents the game map boundaries.
 * This class provides information about the map dimensions.
 */
public class Map {
    // Map dimensions
    private int width;
    private int height;
    
    /**
     * Default constructor initializes the map with default dimensions.
     */
    public Map() {
        this.width = 800;  // Default width
        this.height = 600; // Default height
    }
    
    /**
     * Constructor to initialize the map with specified dimensions.
     * 
     * @param width the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Gets the width of the map.
     * 
     * @return the width of the map
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the map.
     * 
     * @return the height of the map
     */
    public int getHeight() {
        return this.height;
    }
}