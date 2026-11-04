/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions
 * between the snake and the map edges or itself.
 */
public class Map {
    // Default map dimensions
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Map dimensions
    private final int width;
    private final int height;
    
    /**
     * Constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor for the Map class with custom dimensions.
     *
     * @param width  the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given position is within the map boundaries.
     *
     * @param position the position to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(java.awt.Point position) {
        return position.x >= 0 && position.x < width && position.y >= 0 && position.y < height;
    }
    
    /**
     * Checks if a given position collides with the snake's body.
     *
     * @param position the position to check
     * @return true if the position collides with the snake, false otherwise
     */
    public boolean isCollisionWithSnake(java.awt.Point position) {
        // This method would typically check against the snake's body segments
        // For now, we'll assume the snake object is passed in or accessible
        // In a real implementation, this would need access to the snake's body
        // For this simplified version, we'll leave it as a placeholder
        return false;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake the snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        java.awt.Point head = snake.getHeadPosition();
        
        // Check if head is outside map boundaries
        if (!isWithinBounds(head)) {
            return true;
        }
        
        // Check if head collides with any part of the snake's body (excluding head)
        java.util.List<java.awt.Point> body = snake.getBody();
        for (int i = 1; i < body.size(); i++) {  // Start from index 1 to skip head
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Gets the width of the map.
     *
     * @return the width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }
}