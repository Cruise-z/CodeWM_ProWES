/**
 * Map class represents the game map and its boundaries.
 * This class provides information about the playable area of the game.
 */
public class Map {
    // Map boundaries represented as a rectangle
    private final int width;
    private final int height;
    
    /**
     * Default constructor initializes the map with standard dimensions.
     * The map has a width of 800 units and a height of 600 units.
     */
    public Map() {
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Gets the width of the map.
     *
     * @return Width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return Height of the map
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     *
     * @param x X coordinate to check
     * @param y Y coordinate to check
     * @return true if the point is within the map, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        return x >= 0 && x <= width && y >= 0 && y <= height;
    }
}