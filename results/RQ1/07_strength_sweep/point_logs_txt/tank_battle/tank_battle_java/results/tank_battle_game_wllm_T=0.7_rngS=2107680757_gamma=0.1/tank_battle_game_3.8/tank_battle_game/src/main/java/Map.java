/**
 * Map class represents the game map boundaries.
 * This class provides information about the map boundaries
 * which is used by other game entities for collision detection
 * and movement restrictions.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    // Map boundaries represented as a rectangle
    private final Rectangle boundaries;

    /**
     * Constructor for the Map class.
     * Initializes the map boundaries.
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
        return this.boundaries;
    }
}