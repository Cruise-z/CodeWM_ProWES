/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks if positions are occupied.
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
     * @param width  the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given point is within the bounds of the map.
     *
     * @param point the point to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isValidPosition(java.awt.Point point) {
        return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
    }
    
    /**
     * Checks if a given point is occupied by the snake.
     * This method assumes the snake's body is passed in as a parameter.
     *
     * @param point the point to check
     * @param snake the snake whose body positions need to be checked
     * @return true if the point is occupied by the snake, false otherwise
     */
    public boolean isOccupied(java.awt.Point point, java.util.List<java.awt.Point> snakeBody) {
        for (java.awt.Point bodyPart : snakeBody) {
            if (bodyPart.equals(point)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Checks if a given point is occupied by the snake.
     * This overloaded method is used when we don't have direct access to the snake body.
     * It uses a simple implementation for basic collision detection.
     *
     * @param point the point to check
     * @return true if the point is occupied by the snake, false otherwise
     */
    public boolean isOccupied(java.awt.Point point) {
        // This method would typically require access to the snake's body
        // For now, returning false as a placeholder
        // In a full implementation, this would check against the actual snake body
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
        java.awt.Point head = snake.getHead();
        
        // Check if head is out of bounds
        if (!isValidPosition(head)) {
            return true;
        }
        
        // Check if head collides with any body part (excluding the head itself)
        java.util.List<java.awt.Point> body = snake.getBody();
        for (int i = 1; i < body.size(); i++) {
            if (body.get(i).equals(head)) {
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
        return this.width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return this.height;
    }
}