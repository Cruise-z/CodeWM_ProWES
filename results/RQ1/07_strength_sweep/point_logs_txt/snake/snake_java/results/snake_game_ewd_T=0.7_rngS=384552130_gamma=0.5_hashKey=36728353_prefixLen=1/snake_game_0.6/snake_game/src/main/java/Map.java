/**
 * Map represents the game map where the snake moves and interacts with food.
 * It handles boundary checks and collision detection with snake body segments.
 */
public class Map {
    // Default map dimensions
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Map dimensions
    private final int width;
    private final int height;
    
    /**
     * Constructs a new Map instance with default dimensions.
     */
    public Map() {
        this(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
    
    /**
     * Constructs a new Map instance with specified dimensions.
     *
     * @param width  the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given point is within the boundaries of the map.
     *
     * @param point the point to check
     * @return true if the point is within map boundaries, false otherwise
     */
    public boolean isWithinBounds(java.awt.Point point) {
        return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
    }
    
    /**
     * Checks if a given point is occupied by any part of the snake's body.
     *
     * @param point the point to check
     * @return true if the point is occupied by snake body, false otherwise
     */
    public boolean isOccupied(java.awt.Point point) {
        // This method requires access to snake body segments
        // In a full implementation, this would be called with a reference to the snake
        // For now, we'll leave this as a placeholder
        return false;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake the snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        java.awt.Point head = snake.getHead();
        
        // Check if head is outside map boundaries
        if (!isWithinBounds(head)) {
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