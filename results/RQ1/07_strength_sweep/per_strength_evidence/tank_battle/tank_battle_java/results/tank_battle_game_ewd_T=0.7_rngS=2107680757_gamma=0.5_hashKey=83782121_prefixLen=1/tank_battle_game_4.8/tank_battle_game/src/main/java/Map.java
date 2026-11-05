/**
 * Map class represents the game map and its boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries
    private int width;
    private int height;
    
    // Default map size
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
     * @param width The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return A rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(0, 0, width, height);
    }

    /**
     * Checks if a point is within the map boundaries.
     *
     * @param x The x coordinate to check
     * @param y The y coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x <= width && y >= 0 && y <= height;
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