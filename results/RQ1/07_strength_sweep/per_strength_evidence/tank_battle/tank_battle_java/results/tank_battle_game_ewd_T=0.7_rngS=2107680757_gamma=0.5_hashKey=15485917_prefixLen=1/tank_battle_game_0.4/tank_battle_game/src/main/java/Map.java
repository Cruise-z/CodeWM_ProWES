/**
 * Map class represents the game map boundaries.
 * This class provides information about the map dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map.
     * In a more complex implementation, this could return a Rectangle object
     * representing the map boundaries.
     *
     * @return an array containing width and height of the map
     */
    public int[] getBoundaries() {
        return new int[]{DEFAULT_WIDTH, DEFAULT_HEIGHT};
    }
}