/**
 * Map represents the game arena where the snake moves and interacts with food.
 * It handles boundaries, collision detection, and provides information about the game space.
 */
public class Map {
    // Default dimensions of the game map
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Width and height of the game map
    private final int width;
    private final int height;
    
    /**
     * Default constructor initializes the map with default dimensions.
     */
    public Map() {
        this(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
    
    /**
     * Constructor that allows specifying custom dimensions for the map.
     *
     * @param width  The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if the snake has collided with the boundaries of the map.
     *
     * @param snake The snake to check for collisions
     * @return true if the snake has collided with the boundary, false otherwise
     */
    public boolean checkBoundaryCollision(Snake snake) {
        if (snake == null || snake.getBody().isEmpty()) {
            return false;
        }
        
        java.awt.Point head = snake.getHead();
        
        // Check if head is outside the map boundaries
        return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height;
    }
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @param snake The snake to check for collisions
     * @return true if the snake collides with itself, false otherwise
     */
    public boolean checkSelfCollision(Snake snake) {
        if (snake == null) {
            return false;
        }
        
        return snake.collidesWithSelf();
    }
    
    /**
     * Checks if the snake has collided with anything (boundary or self).
     *
     * @param snake The snake to check for collisions
     * @return true if the snake has collided, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        return checkBoundaryCollision(snake) || checkSelfCollision(snake);
    }
    
    /**
     * Gets the width of the game map.
     *
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
}