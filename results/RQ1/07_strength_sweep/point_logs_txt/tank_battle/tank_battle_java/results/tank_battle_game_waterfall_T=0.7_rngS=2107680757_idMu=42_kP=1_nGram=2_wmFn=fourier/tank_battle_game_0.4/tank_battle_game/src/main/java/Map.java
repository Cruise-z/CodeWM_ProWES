/**
 * Map class represents the game map boundaries.
 * This class provides information about the map dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Default constructor for Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        // Map is initialized with default dimensions
    }
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * The boundaries define the playable area of the game.
     *
     * @return a Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        // Return the map boundaries as a rectangle
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
}