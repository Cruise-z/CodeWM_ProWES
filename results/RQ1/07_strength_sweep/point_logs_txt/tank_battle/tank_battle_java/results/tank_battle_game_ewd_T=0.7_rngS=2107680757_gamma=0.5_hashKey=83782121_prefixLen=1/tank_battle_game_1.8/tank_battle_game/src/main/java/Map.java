/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game.
 */
public class Map {
    // Map dimensions
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    
    // Map boundaries represented as a rectangle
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
     * @param width  Width of the map
     * @param height Height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return The map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(0, 0, width, height);
    }

    /**
     * Gets the width of the map.
     * 
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the map.
     * 
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
}