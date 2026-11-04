/**
 * Map class represents the game map and contains boundaries information.
 * This class provides information about the game map boundaries.
 */
public class Map {
    
    /** The width of the game map */
    private static final int WIDTH = 800;
    
    /** The height of the game map */
    private static final int HEIGHT = 600;
    
    /** The left boundary of the map */
    private static final int LEFT_BOUNDARY = 0;
    
    /** The right boundary of the map */
    private static final int RIGHT_BOUNDARY = WIDTH;
    
    /** The top boundary of the map */
    private static final int TOP_BOUNDARY = 0;
    
    /** The bottom boundary of the map */
    private static final int BOTTOM_BOUNDARY = HEIGHT;
    
    /**
     * Gets the boundaries of the game map.
     * 
     * @return An array representing the boundaries [left, top, right, bottom]
     */
    public int[] getBoundaries() {
        return new int[] {LEFT_BOUNDARY, TOP_BOUNDARY, RIGHT_BOUNDARY, BOTTOM_BOUNDARY};
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return true if the point is within boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        int[] boundaries = getBoundaries();
        return x >= boundaries[0] && x <= boundaries[2] && 
               y >= boundaries[1] && y <= boundaries[3];
    }
}