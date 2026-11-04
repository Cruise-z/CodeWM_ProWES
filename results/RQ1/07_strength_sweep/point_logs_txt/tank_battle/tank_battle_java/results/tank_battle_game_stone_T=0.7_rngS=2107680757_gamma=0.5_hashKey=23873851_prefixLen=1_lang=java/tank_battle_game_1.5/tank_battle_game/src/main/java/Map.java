/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries
    private int width;
    private int height;

    /**
     * Default constructor initializes map with standard dimensions.
     */
    public Map() {
        this.width = 800;
        this.height = 600;
    }

    /**
     * Constructor for Map with custom dimensions.
     *
     * @param width  map width
     * @param height map height
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Get the width of the map.
     *
     * @return map width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Get the height of the map.
     *
     * @return map height
     */
    public int getHeight() {
        return height;
    }

    /**
     * Check if a point is within map boundaries.
     *
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x <= width && y >= 0 && y <= height;
    }
}