/**
 * Map represents the game arena where the snake moves and interacts with food.
 * It handles boundary checks and collision detection for the snake.
 */
public class Map {
    // Default dimensions of the game map
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Dimensions of the game map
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
     * @param width  Width of the map
     * @param height Height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if the snake has collided with the boundaries of the map.
     * A collision occurs when the snake's head moves outside the map boundaries.
     *
     * @param snake The snake to check for collision
     * @return true if collision detected, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        Snake.Position head = snake.getHead();
        
        // Check if head is outside the map boundaries
        return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height;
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