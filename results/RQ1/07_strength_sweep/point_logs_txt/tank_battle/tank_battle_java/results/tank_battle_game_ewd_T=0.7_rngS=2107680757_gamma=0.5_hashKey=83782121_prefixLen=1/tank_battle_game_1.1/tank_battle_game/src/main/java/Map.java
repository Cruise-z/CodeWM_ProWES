/**
 * Map class represents the game map and its boundaries.
 * This class provides information about the playable area of the game.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    // Map boundaries represented as a rectangle
    private Rectangle boundaries;

    /**
     * Constructor initializes the map with default boundaries.
     */
    public Map() {
        this.boundaries = new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }

    /**
     * Gets the boundaries of the map.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return boundaries;
    }
}