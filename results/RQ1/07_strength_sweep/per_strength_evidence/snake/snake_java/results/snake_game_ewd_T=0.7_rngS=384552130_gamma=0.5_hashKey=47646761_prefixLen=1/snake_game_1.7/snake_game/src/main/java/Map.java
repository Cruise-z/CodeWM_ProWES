/**
 * Map represents the game area where the snake moves and interacts with food.
 * It handles boundary checks and collision detection for the snake.
 */
public class Map {
    // Default dimensions of the game map
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Width and height of the game map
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
     * @param width  The width of the game map
     * @param height The height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if the snake has collided with the boundaries of the map.
     * Also checks for self-collision (snake hitting its own body).
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        Snake.Position head = snake.getHeadPosition();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self-collision (head hitting body)
        for (Snake.Position segment : snake.getBody()) {
            if (head.equals(segment)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Returns the width of the game map.
     *
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Returns the height of the game map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
}