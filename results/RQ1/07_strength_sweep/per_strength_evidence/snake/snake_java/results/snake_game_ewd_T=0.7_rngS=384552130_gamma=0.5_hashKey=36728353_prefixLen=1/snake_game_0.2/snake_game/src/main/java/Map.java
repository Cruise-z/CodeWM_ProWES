/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions between
 * the snake and the map boundaries or the snake's own body.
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
     * Checks if the given point is within the map boundaries.
     * 
     * @param point The point to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isInBounds(java.awt.Point point) {
        return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
    }
    
    /**
     * Checks if the given point collides with any segment of the snake's body.
     * 
     * @param point The point to check for collision
     * @return true if the point collides with the snake's body, false otherwise
     */
    public boolean isCollidingWithSnake(java.awt.Point point) {
        // This method would typically receive the snake's body segments
        // For now, we'll assume the snake object is passed in or accessible
        // Since we don't have direct access to snake in this class,
        // we'll need to handle this differently in the real implementation
        
        // Placeholder implementation - in a real scenario, this would check
        // against the snake's body segments
        return false;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * 
     * @param snake The snake to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        java.awt.Point head = snake.getHead();
        
        // Check if head is out of bounds
        if (!isInBounds(head)) {
            return true;
        }
        
        // Check if head collides with any body segment (excluding the head itself)
        java.util.List<java.awt.Point> body = snake.getBody();
        for (int i = 1; i < body.size(); i++) { // Start from index 1 to skip head
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        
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