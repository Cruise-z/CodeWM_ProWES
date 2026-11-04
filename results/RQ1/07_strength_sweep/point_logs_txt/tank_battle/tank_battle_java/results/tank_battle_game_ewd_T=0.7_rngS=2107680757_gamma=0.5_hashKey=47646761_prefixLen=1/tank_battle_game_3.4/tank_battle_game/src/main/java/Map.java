/**
 * Map class represents the game map boundaries.
 * It provides information about the map's dimensions and boundaries.
 */
public class Map {
    
    /** The width of the game map */
    private static final int WIDTH = 800;
    
    /** The height of the game map */
    private static final int HEIGHT = 600;
    
    /**
     * Gets the boundaries of the game map.
     * 
     * @return An integer array containing [width, height] of the map
     */
    public int[] getBoundaries() {
        return new int[]{WIDTH, HEIGHT};
    }
}