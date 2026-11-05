/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    
    // Map dimensions
    private int width;
    private int height;

    /**
     * Constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }

    /**
     * Constructor for the Map class with custom dimensions.
     * 
     * @param width the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Gets the boundaries of the map.
     * 
     * @return the width and height of the map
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