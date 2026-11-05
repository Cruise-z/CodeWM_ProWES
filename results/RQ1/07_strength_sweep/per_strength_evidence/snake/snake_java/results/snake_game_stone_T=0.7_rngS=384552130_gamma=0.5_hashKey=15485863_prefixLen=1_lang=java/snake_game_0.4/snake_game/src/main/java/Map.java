/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions with snake body.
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
     * Checks if a given point is within the map boundaries.
     * 
     * @param point The point to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isInBounds(java.awt.Point point) {
        return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
    }
    
    /**
     * Checks if a given point is occupied by the snake.
     * 
     * @param point The point to check
     * @return true if the point is occupied by the snake, false otherwise
     */
    public boolean isOccupiedBySnake(java.awt.Point point) {
        // This method requires access to snake body segments
        // Since we don't have direct access to snake in this class,
        // we need to pass the snake object to this method
        // For now, we'll leave this as a placeholder
        // In a real implementation, we would need to either:
        // 1. Pass the snake object to this method, or
        // 2. Have a reference to the snake through composition
        // For this simplified version, we'll assume the collision checking
        // is handled elsewhere in the game logic
        
        // Placeholder implementation - in a real system this would check
        // against the actual snake body positions
        return false;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * 
     * @param snake The snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake head position
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
        if (!isInBounds(head)) {
            return true;
        }
        
        // Check self-collision (head collides with body)
        java.util.List<java.awt.Point> body = snake.getBody();
        // Skip the head (index 0) since it's always at the head position
        for (int i = 1; i < body.size(); i++) {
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