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
     * Checks if a given position collides with the map boundaries.
     *
     * @param position an array containing [x, y] coordinates to check
     * @return true if the position is outside the map boundaries, false otherwise
     */
    public boolean checkCollision(int[] position) {
        int x = position[0];
        int y = position[1];
        
        // Check if position is outside the map boundaries
        return x < 0 || x >= width || y < 0 || y >= height;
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