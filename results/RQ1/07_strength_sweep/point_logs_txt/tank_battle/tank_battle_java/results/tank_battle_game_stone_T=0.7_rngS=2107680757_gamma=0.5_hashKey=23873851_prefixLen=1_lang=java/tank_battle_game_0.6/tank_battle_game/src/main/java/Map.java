/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game.
 */
public class Map {
    // Map boundaries
    private int minX;
    private int minY;
    private int maxX;
    private int maxY;

    /**
     * Default constructor initializes map boundaries.
     * Sets default boundaries for a typical game map.
     */
    public Map() {
        this.minX = 0;
        this.minY = 0;
        this.maxX = 800;
        this.maxY = 600;
    }

    /**
     * Constructor initializes map boundaries with specified values.
     *
     * @param minX minimum x coordinate
     * @param minY minimum y coordinate
     * @param maxX maximum x coordinate
     * @param maxY maximum y coordinate
     */
    public Map(int minX, int minY, int maxX, int maxY) {
        this.minX = minX;
        this.minY = minY;
        this.maxX = maxX;
        this.maxY = maxY;
    }

    /**
     * Gets the boundaries of the map as a rectangle.
     * This method returns the playable area of the map.
     *
     * @return rectangle representing map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(minX, minY, maxX - minX, maxY - minY);
    }

    /**
     * Checks if a point is within the map boundaries.
     *
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        return x >= minX && x <= maxX && y >= minY && y <= maxY;
    }

    /**
     * Gets the minimum x coordinate of the map.
     *
     * @return minimum x coordinate
     */
    public int getMinX() {
        return minX;
    }

    /**
     * Gets the minimum y coordinate of the map.
     *
     * @return minimum y coordinate
     */
    public int getMinY() {
        return minY;
    }

    /**
     * Gets the maximum x coordinate of the map.
     *
     * @return maximum x coordinate
     */
    public int getMaxX() {
        return maxX;
    }

    /**
     * Gets the maximum y coordinate of the map.
     *
     * @return maximum y coordinate
     */
    public int getMaxY() {
        return maxY;
    }
}