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
     * Checks if the snake has collided with the boundaries of the map.
     *
     * @param snake The snake to check for collision
     * @return true if collision with boundary occurs, false otherwise
     */
    public boolean checkBoundaryCollision(Snake snake) {
        if (snake == null) {
            return false;
        }
        
        java.awt.Point head = snake.getHead();
        if (head == null) {
            return false;
        }
        
        // Check if head is outside the map boundaries
        return head.x < 0 || head.x >= width || head.y < 0 || head.y >= height;
    }
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @param snake The snake to check for collision
     * @return true if collision with self occurs, false otherwise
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
     * @param snake The snake to check for collision
     * @return true if any collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            return false;
        }
        
        // Check for boundary collision or self collision
        return checkBoundaryCollision(snake) || checkSelfCollision(snake);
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