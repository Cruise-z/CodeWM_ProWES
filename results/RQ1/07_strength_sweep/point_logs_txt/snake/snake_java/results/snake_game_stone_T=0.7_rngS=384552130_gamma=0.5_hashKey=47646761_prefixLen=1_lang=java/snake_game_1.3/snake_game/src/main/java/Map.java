/**
 * Map represents the game area where the snake moves and interacts with food.
 * It handles boundaries and collision detection for the snake.
 */
public class Map {
    // Default width of the game map
    private static final int DEFAULT_WIDTH = 20;
    
    // Default height of the game map
    private static final int DEFAULT_HEIGHT = 20;
    
    // Width of the game map
    private final int width;
    
    // Height of the game map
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
     * @param width  Width of the map
     * @param height Height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if the snake has collided with the boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            return true;
        }
        
        // Get the snake's head position
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self-collision
        return snake.collidesWithSelf();
    }
    
    /**
     * Gets the width of the game map.
     *
     * @return Width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return Height of the map
     */
    public int getHeight() {
        return height;
    }
}