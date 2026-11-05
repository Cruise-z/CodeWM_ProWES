/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions
 * between the snake and the map boundaries or the snake itself.
 */
public class Map {
    // Default map dimensions
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Map dimensions
    private int width;
    private int height;
    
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
     * Checks if the given position is within the map boundaries.
     *
     * @param position The position to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isInBounds(java.awt.Point position) {
        return position.x >= 0 && position.x < width && 
               position.y >= 0 && position.y < height;
    }
    
    /**
     * Checks if the given position collides with the snake's body.
     *
     * @param position The position to check for collision
     * @return true if the position collides with the snake, false otherwise
     */
    public boolean isCollisionWithSnake(java.awt.Point position) {
        // This method would typically check against the snake's body segments
        // For now, we'll assume the snake is passed in or accessible through some means
        // In a full implementation, this would require access to the snake object
        // Since we don't have direct access here, we'll leave this as a placeholder
        // In practice, this would be implemented by checking against the snake's body segments
        
        // Placeholder implementation - in a real game this would check against snake body
        return false;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        java.awt.Point head = snake.getHead();
        
        // Check if head is out of bounds
        if (!isInBounds(head)) {
            return true;
        }
        
        // Check if head collides with snake's body (excluding the head itself)
        java.util.List<java.awt.Point> body = snake.getBody();
        for (int i = 1; i < body.size(); i++) { // Start from index 1 to skip head
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        
        // No collision detected
        return false;
    }
    
    /**
     * Gets the width of the map.
     *
     * @return The width of the map
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return this.height;
    }
}