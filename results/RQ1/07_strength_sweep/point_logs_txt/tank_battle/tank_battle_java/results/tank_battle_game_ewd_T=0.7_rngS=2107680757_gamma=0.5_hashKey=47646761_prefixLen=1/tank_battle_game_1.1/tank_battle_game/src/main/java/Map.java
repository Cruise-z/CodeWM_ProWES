/**
 * Map class represents the game map boundaries.
 * This class provides information about the map dimensions
 * which is used for collision detection and boundary checking.
 */
public class Map {
    
    // Map dimensions
    private int width;
    private int height;
    
    /**
     * Default constructor initializes the map with standard dimensions.
     */
    public Map() {
        // Set default map dimensions
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Constructor to initialize a map with specified dimensions.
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
     * This method returns the width and height of the map.
     *
     * @return the width and height of the map
     */
    public Rectangle getBoundaries() {
        return new Rectangle(width, height);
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
}