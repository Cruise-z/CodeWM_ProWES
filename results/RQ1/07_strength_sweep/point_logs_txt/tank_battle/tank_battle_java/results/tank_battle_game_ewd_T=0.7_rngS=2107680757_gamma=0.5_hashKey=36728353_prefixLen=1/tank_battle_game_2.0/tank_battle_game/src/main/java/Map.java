/**
 * Map class represents the game map boundaries.
 * It provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    // Map boundaries as a rectangle
    private Rectangle boundaries;

    /**
     * Constructor initializes the map boundaries.
     */
    public Map() {
        // Initialize the boundaries rectangle with default dimensions
        this.boundaries = new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }

    /**
     * Gets the boundaries of the map.
     *
     * @return the boundaries as a Rectangle object
     */
    public Rectangle getBoundaries() {
        return boundaries;
    }
}