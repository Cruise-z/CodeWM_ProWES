/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions
 * between the snake and the map edges or itself.
 */
public class Map {
    // Default dimensions of the game map
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Map dimensions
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
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake the snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        int[] head = snake.getHead();
        int headX = head[0];
        int headY = head[1];
        
        // Check if snake hits the boundary of the map
        if (headX < 0 || headX >= width || headY < 0 || headY >= height) {
            return true;
        }
        
        // Check if snake collides with itself
        // We don't count the head as a collision with itself
        for (int i = 1; i < snake.getBody().size(); i++) {
            int[] segment = snake.getBody().get(i);
            if (headX == segment[0] && headY == segment[1]) {
                return true;
            }
        }
        
        // No collision detected
        return false;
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