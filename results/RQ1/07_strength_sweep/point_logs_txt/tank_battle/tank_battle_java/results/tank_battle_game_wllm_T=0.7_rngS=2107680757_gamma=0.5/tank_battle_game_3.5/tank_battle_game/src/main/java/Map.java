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
    
    // Constants
    private static final int DEFAULT_MIN_X = 0;
    private static final int DEFAULT_MIN_Y = 0;
    private static final int DEFAULT_MAX_X = 800;
    private static final int DEFAULT_MAX_Y = 600;

    /**
     * Constructor initializes the map with default boundaries.
     */
    public Map() {
        this.minX = DEFAULT_MIN_X;
        this.minY = DEFAULT_MIN_Y;
        this.maxX = DEFAULT_MAX_X;
        this.maxY = DEFAULT_MAX_Y;
    }

    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(minX, minY, maxX - minX, maxY - minY);
    }
}