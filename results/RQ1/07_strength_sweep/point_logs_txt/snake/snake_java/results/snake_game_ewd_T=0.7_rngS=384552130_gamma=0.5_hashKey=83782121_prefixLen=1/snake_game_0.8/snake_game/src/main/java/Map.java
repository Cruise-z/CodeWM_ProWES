/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions.
 */
public class Map {
    // Default width and height of the game map
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Dimensions of the game map
    private final int width;
    private final int height;

    /**
     * Constructor initializes the game map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }

    /**
     * Constructor initializes the game map with specified dimensions.
     *
     * @param width  the width of the game map
     * @param height the height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Checks if a given position is within the bounds of the map.
     *
     * @param x the x-coordinate to check
     * @param y the y-coordinate to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }

    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake the snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        int[] head = snake.getHead();
        
        // Check if head is outside map boundaries
        if (!isWithinBounds(head[0], head[1])) {
            return true;
        }
        
        // Check if head collides with any body segment (excluding the head itself)
        java.util.List<int[]> body = snake.getBody();
        for (int i = 1; i < body.size(); i++) {
            int[] segment = body.get(i);
            if (segment[0] == head[0] && segment[1] == head[1]) {
                return true;
            }
        }
        
        // No collision detected
        return false;
    }

    /**
     * Gets the width of the game map.
     *
     * @return the width of the game map
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the game map.
     *
     * @return the height of the game map
     */
    public int getHeight() {
        return height;
    }
}