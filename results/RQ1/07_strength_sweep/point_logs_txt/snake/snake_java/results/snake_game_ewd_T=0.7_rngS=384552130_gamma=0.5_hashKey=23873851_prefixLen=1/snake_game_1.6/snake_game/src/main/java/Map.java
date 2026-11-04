/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions.
 */
public class Map {
    // Default map dimensions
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
     * @param width  The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if the snake collides with the map boundaries or with itself.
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
        if (snake.collidesWithSelf()) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Checks if the snake's head collides with the map boundaries.
     *
     * @param snake The snake to check
     * @return true if boundary collision occurs, false otherwise
     */
    private boolean checkBoundaryCollision(Snake snake) {
        java.awt.Point head = snake.getHead();
        
        // Check if head is outside the map boundaries
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Checks if there is a snake at the given position.
     *
     * @param position The position to check
     * @return true if snake is at the position, false otherwise
     */
    public boolean isSnakeAtPosition(java.awt.Point position) {
        // This method would need access to snake segments
        // For now, we'll assume it's implemented elsewhere
        // In a full implementation, this would check against snake body positions
        return false;
    }
    
    /**
     * Gets the width of the map.
     *
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
}