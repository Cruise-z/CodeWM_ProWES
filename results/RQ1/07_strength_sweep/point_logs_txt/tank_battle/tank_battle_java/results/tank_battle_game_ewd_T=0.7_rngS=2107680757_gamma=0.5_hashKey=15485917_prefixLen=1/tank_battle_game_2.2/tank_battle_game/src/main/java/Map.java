/**
 * Map class represents the game map boundaries.
 * This class provides information about the map dimensions and boundaries.
 */
public class Map {
    // Map properties
    private int width;
    private int height;
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;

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
     * Gets the boundaries of the map as a rectangle.
     * This method returns the dimensions of the map.
     *
     * @return the width and height of the map
     */
    public int[] getBoundaries() {
        return new int[]{width, height};
    }

    /**
     * Gets the width of the map.
     *
     * @return the width of the map
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }
}