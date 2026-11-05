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
     * Constructor initializes the map with default boundaries.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }

    /**
     * Constructor initializes the map with specified boundaries.
     *
     * @param width map width
     * @param height map height
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Gets the width of the map.
     * 
     * @return map width
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Gets the height of the map.
     * 
     * @return map height
     */
    public int getHeight() {
        return this.height;
    }

    /**
     * Checks if the given coordinates are within the map boundaries.
     * 
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if coordinates are within boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x < this.width && y >= 0 && y < this.height;
    }

    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, this.width, this.height);
    }
}