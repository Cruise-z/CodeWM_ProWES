/**
 * Map class represents the game map boundaries.
 * It provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map boundaries (default values)
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Default constructor for the Map class.
     */
    public Map() {
        // Map is initialized with default boundaries
    }
    
    /**
     * Gets the boundaries of the map.
     * 
     * @return an integer array containing [width, height] of the map
     */
    public int[] getBoundaries() {
        return new int[]{MAP_WIDTH, MAP_HEIGHT};
    }
}