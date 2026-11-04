/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries
    private int minX;
    private int minY;
    private int maxX;
    private int maxY;
    
    /**
     * Default constructor for Map class.
     * Initializes map boundaries with default values.
     */
    public Map() {
        this.minX = 0;
        this.minY = 0;
        this.maxX = 800;  // Default maximum X coordinate
        this.maxY = 600;  // Default maximum Y coordinate
    }
    
    /**
     * Gets the minimum X coordinate of the map boundaries.
     * 
     * @return The minimum X coordinate
     */
    public int getMinX() {
        return this.minX;
    }
    
    /**
     * Gets the minimum Y coordinate of the map boundaries.
     * 
     * @return The minimum Y coordinate
     */
    public int getMinY() {
        return this.minY;
    }
    
    /**
     * Gets the maximum X coordinate of the map boundaries.
     * 
     * @return The maximum X coordinate
     */
    public int getMaxX() {
        return this.maxX;
    }
    
    /**
     * Gets the maximum Y coordinate of the map boundaries.
     * 
     * @return The maximum Y coordinate
     */
    public int getMaxY() {
        return this.maxY;
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x The x coordinate to check
     * @param y The y coordinate to check
     * @return true if the point is within boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        return x >= this.minX && x <= this.maxX && y >= this.minY && y <= this.maxY;
    }
}