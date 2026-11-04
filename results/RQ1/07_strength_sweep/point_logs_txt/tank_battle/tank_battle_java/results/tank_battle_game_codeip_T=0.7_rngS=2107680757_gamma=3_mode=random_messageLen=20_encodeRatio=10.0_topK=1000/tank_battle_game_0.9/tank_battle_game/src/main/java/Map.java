/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries represented as width and height
    private int width;
    private int height;
    
    /**
     * Default constructor for Map class.
     * Initializes map with default boundaries.
     */
    public Map() {
        // Set default map boundaries
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Constructor for Map class with custom boundaries.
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
        return width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return map height
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     *
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x <= width && y >= 0 && y <= height;
    }
}