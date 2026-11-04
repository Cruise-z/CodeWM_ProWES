/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game.
 */
public class Map {
    // Map boundaries
    private int width;
    private int height;
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;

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
     * Get the boundaries of the map as a rectangle.
     * This method returns the width and height of the map.
     *
     * @return the width and height of the map
     */
    public int getWidth() {
        return width;
    }

    /**
     * Get the height of the map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }
}