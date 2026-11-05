/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides information about the map dimensions.
 */
public class Map {
    /** The width of the game map */
    private final int width;
    
    /** The height of the game map */
    private final int height;

    /**
     * Constructor for the Map class.
     * Initializes the map with specified dimensions.
     *
     * @param width the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Default constructor for the Map class.
     * Initializes the map with standard dimensions (20x20).
     */
    public Map() {
        this(20, 20);
    }

    /**
     * Checks if a given point is within the boundaries of the map.
     * Also checks for collisions with the map edges.
     *
     * @param point the point to check for collision
     * @return true if the point collides with the map boundary, false otherwise
     */
    public boolean checkCollision(Point point) {
        return point.x < 0 || point.x >= width || point.y < 0 || point.y >= height;
    }

    /**
     * Gets the width of the game map.
     *
     * @return the width of the map
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the game map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }
}