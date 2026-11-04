/**
 * Map class represents the game map boundaries.
 * This class provides information about the map's dimensions
 * and helps in boundary checking for game entities.
 */
public class Map {
    // Map dimensions
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    
    // Map boundaries represented as rectangle
    private int width;
    private int height;

    /**
     * Default constructor initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }

    /**
     * Constructor to create a map with specified dimensions.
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

    /**
     * Checks if the given coordinates are within the map boundaries.
     *
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @return true if coordinates are within boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x <= this.width && y >= 0 && y <= this.height;
    }
}