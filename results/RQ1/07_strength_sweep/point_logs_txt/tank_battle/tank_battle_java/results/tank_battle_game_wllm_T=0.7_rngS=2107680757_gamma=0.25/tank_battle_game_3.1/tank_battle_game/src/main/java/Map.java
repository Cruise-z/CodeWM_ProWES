/**
 * Map class represents the game map boundaries.
 * This class provides information about the map dimensions
 * and handles boundary-related operations.
 */
public class Map {
    // Map dimensions
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    
    // Map boundaries represented as a rectangle
    private final int width;
    private final int height;

    /**
     * Default constructor initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }

    /**
     * Constructor that allows specifying custom map dimensions.
     *
     * @param width The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Gets the boundaries of the map as a rectangle.
     * This method returns the dimensions of the map which can be used
     * for boundary collision detection.
     *
     * @return A rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(0, 0, this.width, this.height);
    }
}