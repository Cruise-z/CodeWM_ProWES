/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries represented as a rectangle
    private int width;
    private int height;
    
    /**
     * Default constructor initializes the map with standard dimensions.
     */
    public Map() {
        // Set default map dimensions
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * This method returns the playable area of the game.
     *
     * @return the map boundaries as an integer array [width, height]
     */
    public int[] getBoundaries() {
        return new int[]{width, height};
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x the x-coordinate to check
     * @param y the y-coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean contains(int x, int y) {
        return x >= 0 && x <= width && y >= 0 && y <= height;
    }
}