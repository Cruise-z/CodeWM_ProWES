/**
 * Map class represents the game map boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map boundaries
    private java.awt.Rectangle boundaries;
    
    /**
     * Default constructor for Map class.
     * Initializes the map with default boundaries.
     */
    public Map() {
        // Set default map boundaries (x, y, width, height)
        this.boundaries = new java.awt.Rectangle(0, 0, 800, 600);
    }
    
    /**
     * Gets the boundaries of the map.
     * 
     * @return Rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return boundaries;
    }
}