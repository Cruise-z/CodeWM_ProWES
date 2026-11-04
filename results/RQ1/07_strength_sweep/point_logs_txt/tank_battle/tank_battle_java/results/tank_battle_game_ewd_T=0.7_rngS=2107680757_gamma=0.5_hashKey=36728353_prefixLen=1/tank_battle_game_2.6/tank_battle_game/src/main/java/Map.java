/**
 * Map class represents the game map with boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    /** The width of the map */
    private int width;
    
    /** The height of the map */
    private int height;

    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = 800;  // Default map width
        this.height = 600; // Default map height
    }

    /**
     * Gets the boundaries of the map as a rectangle.
     * In a real implementation, this could be more complex.
     *
     * @return a rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(0, 0, this.width, this.height);
    }

    /**
     * Gets the width of the map.
     *
     * @return the width of the map
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }
}