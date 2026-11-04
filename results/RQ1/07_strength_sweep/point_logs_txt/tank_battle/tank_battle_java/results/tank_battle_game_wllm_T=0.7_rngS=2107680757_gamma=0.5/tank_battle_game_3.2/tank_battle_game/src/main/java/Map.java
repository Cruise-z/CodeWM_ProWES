/**
 * Map class represents the game map boundaries.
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
     * @param width Width of the map
     * @param height Height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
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
     * Checks if a point is within the map boundaries.
     *
     * @param x X coordinate to check
     * @param y Y coordinate to check
     * @return true if the point is within boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        return x >= 0 && x < this.width && y >= 0 && y < this.height;
    }

    /**
     * Gets the boundaries of the map as a rectangle-like representation.
     * Note: This is a simplified representation for collision detection.
     *
     * @return An array containing [x, y, width, height] representing the map boundaries
     */
    public int[] getBoundaries() {
        return new int[]{0, 0, this.width, this.height};
    }
}