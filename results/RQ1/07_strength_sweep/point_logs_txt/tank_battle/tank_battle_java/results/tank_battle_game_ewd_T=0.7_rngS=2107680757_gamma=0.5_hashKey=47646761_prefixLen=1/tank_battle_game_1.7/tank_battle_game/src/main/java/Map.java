/**
 * Map class represents the game map boundaries.
 * It provides information about the map's dimensions and boundaries.
 */
public class Map {
    
    // Map boundaries
    private int width;
    private int height;
    
    /**
     * Constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = 800;  // Default map width
        this.height = 600; // Default map height
    }
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, this.width, this.height);
    }
    
    /**
     * Gets the width of the map.
     * 
     * @return map width
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the map.
     * 
     * @return map height
     */
    public int getHeight() {
        return this.height;
    }
}