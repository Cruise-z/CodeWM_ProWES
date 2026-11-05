/**
 * Map class represents the game map boundaries.
 * It provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map boundaries (default values)
    private int width;
    private int height;
    
    /**
     * Default constructor initializes map with default boundaries.
     */
    public Map() {
        // Set default map dimensions
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Constructor to create a map with specified dimensions.
     *
     * @param width map width
     * @param height map height
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Get the map boundaries as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(0, 0, width, height);
    }
    
    /**
     * Get the map width.
     *
     * @return map width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Set the map width.
     *
     * @param width new map width
     */
    public void setWidth(int width) {
        this.width = width;
    }
    
    /**
     * Get the map height.
     *
     * @return map height
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Set the map height.
     *
     * @param height new map height
     */
    public void setHeight(int height) {
        this.height = height;
    }
}