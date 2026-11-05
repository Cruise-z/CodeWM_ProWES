/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries represented as width and height
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map.
     * 
     * @return width and height of the map
     */
    public int[] getBoundaries() {
        return new int[]{WIDTH, HEIGHT};
    }
    
    /**
     * Checks if a given position is within the map boundaries.
     * 
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if position is within boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x <= WIDTH && y >= 0 && y <= HEIGHT;
    }
}