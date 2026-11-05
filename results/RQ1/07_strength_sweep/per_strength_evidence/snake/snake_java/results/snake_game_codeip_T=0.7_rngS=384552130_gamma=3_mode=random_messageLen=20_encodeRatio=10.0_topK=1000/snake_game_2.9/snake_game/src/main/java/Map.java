/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks if positions are valid.
 */
public class Map {
    // Default dimensions of the game map
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Width and height of the map
    private final int width;
    private final int height;

    /**
     * Constructor initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }

    /**
     * Constructor initializes the map with specified dimensions.
     *
     * @param width  the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Checks if a given position is within the boundaries of the map.
     *
     * @param x the x-coordinate to check
     * @param y the y-coordinate to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isValidPosition(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }

    /**
     * Checks if a given position collides with the map boundaries.
     *
     * @param x the x-coordinate to check
     * @param y the y-coordinate to check
     * @return true if the position is outside the map boundaries, false otherwise
     */
    public boolean isOutOfBounds(int x, int y) {
        return !isValidPosition(x, y);
    }

    /**
     * Checks if the given position collides with the map boundaries.
     * This method is used to detect if the snake hits the walls.
     *
     * @param position an array containing [x, y] coordinates to check
     * @return true if the position is out of bounds, false otherwise
     */
    public boolean checkCollision(int[] position) {
        if (position == null || position.length < 2) {
            return true; // Consider invalid positions as collisions
        }
        return isOutOfBounds(position[0], position[1]);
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