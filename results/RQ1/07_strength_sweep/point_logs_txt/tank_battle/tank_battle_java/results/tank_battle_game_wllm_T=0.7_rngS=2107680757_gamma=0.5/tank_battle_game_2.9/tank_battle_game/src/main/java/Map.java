/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries
    private int width;
    private int height;
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(0, 0, width, height);
    }
    
    /**
     * Gets the width of the map.
     * 
     * @return width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     * 
     * @return height of the map
     */
    public int getHeight() {
        return height;
    }
}