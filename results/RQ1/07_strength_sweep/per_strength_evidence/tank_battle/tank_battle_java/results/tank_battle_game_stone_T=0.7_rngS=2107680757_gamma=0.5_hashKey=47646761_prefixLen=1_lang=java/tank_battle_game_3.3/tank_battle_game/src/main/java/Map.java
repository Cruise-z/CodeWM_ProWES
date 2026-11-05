/**
 * Map class represents the game map boundaries.
 * This class provides information about the map dimensions
 * and helps with boundary checking for game entities.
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
    
    /**
     * Checks if a given coordinate is within the map boundaries.
     * 
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return true if the coordinate is within the map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x <= WIDTH && y >= 0 && y <= HEIGHT;
    }
}