/**
 * Map class represents the game map and its boundaries.
 * This class provides information about the playable area of the game.
 */
public class Map {
    // Map boundaries represented as a rectangle
    private int width;
    private int height;
    
    /**
     * Default constructor initializes the map with standard dimensions.
     */
    public Map() {
        // Set default map size
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Get the boundaries of the map as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(0, 0, this.width, this.height);
    }
    
    /**
     * Get the width of the map.
     * 
     * @return map width
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Get the height of the map.
     * 
     * @return map height
     */
    public int getHeight() {
        return this.height;
    }
}