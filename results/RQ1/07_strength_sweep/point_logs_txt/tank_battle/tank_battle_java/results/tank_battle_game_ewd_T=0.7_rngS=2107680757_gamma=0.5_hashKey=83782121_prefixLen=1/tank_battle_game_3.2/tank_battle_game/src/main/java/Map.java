/**
 * Map class represents the game map boundaries.
 * It provides information about the playable area of the game.
 */
public class Map {
    // Map dimensions
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    
    // Map boundaries represented as a rectangle
    private final java.awt.Rectangle boundaries;

    /**
     * Constructor initializes the map with default dimensions.
     */
    public Map() {
        this.boundaries = new java.awt.Rectangle(0, 0, DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }

    /**
     * Gets the boundaries of the map.
     *
     * @return A Rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return this.boundaries;
    }
}