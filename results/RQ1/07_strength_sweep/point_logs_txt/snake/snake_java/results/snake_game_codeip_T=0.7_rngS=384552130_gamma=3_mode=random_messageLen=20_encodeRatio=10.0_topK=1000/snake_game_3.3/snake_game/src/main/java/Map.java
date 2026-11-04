/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions
 * between the snake and the map boundaries or the snake itself.
 */
public class Map {
    // Default width and height of the game map
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Width and height of the game map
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
     * @param width  The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if the snake has collided with the map boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Check boundary collision
        if (checkBoundaryCollision(snake)) {
            return true;
        }
        
        // Check self collision
        return snake.collidesWithSelf();
    }
    
    /**
     * Checks if the snake has collided with the map boundaries.
     *
     * @param snake The snake to check for boundary collision
     * @return true if boundary collision occurs, false otherwise
     */
    private boolean checkBoundaryCollision(Snake snake) {
        Position head = snake.getHead();
        
        // Check if head is outside the map boundaries
        return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height;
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