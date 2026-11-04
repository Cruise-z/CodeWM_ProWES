/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries represented as a rectangle
    private int minX;
    private int minY;
    private int maxX;
    private int maxY;
    
    /**
     * Default constructor initializes the map with default boundaries.
     * The map extends from (0, 0) to (800, 600).
     */
    public Map() {
        this.minX = 0;
        this.minY = 0;
        this.maxX = 800;
        this.maxY = 600;
    }
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * The rectangle defines the playable area of the game.
     *
     * @return a rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(minX, minY, maxX - minX, maxY - minY);
    }
}