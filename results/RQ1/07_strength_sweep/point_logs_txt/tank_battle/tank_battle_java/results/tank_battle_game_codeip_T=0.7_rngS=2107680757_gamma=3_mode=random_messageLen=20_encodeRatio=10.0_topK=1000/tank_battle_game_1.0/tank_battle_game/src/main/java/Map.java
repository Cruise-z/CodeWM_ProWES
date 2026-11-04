/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries represented as width and height
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    
    // Map dimensions
    private final int width;
    private final int height;

    /**
     * Constructor initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }

    /**
     * Constructor initializes the map with specified dimensions.
     *
     * @param width the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Gets the boundaries of the map as a rectangle.
     * Note: This implementation returns a simple representation of boundaries.
     * In a more complex implementation, this could return a proper Rectangle object.
     *
     * @return an array containing width and height of the map
     */
    public int[] getBoundaries() {
        return new int[]{this.width, this.height};
    }
}