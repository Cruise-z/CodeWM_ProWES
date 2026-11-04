/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game world.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Default constructor for Map class.
     * Initializes the map with default boundaries.
     */
    public Map() {
        // Map is initialized with default dimensions
    }
    
    /**
     * Gets the boundaries of the map.
     * 
     * @return The rectangle representing map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
}