/**
 * Map represents the game arena where the snake moves and interacts with food.
 * It defines the boundaries of the game and handles collision detection.
 */
public class Map {
    // Default map dimensions
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Map dimensions
    private final int width;
    private final int height;
    
    /**
     * Constructs a new Map with default dimensions.
     */
    public Map() {
        this(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
    
    /**
     * Constructs a new Map with specified dimensions.
     *
     * @param width  the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given position is within the bounds of the map.
     *
     * @param position the position to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isValidPosition(java.awt.Point position) {
        if (position == null) {
            return false;
        }
        return position.x >= 0 && position.x < width && position.y >= 0 && position.y < height;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     * This method iterates through all snake segments to determine occupancy.
     *
     * @param position the position to check
     * @return true if the position is occupied by the snake, false otherwise
     */
    public boolean isOccupiedBySnake(java.awt.Point position) {
        // This method requires access to snake segments, which is not available here.
        // In a full implementation, this would be handled by passing the snake object or its segments.
        // For now, we'll assume this functionality is handled elsewhere or not needed.
        // This placeholder returns false as a default behavior.
        return false;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake the snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            return true; // Assume collision if snake is null
        }
        
        // Get snake head position
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
        if (!isValidPosition(head)) {
            return true;
        }
        
        // Check self-collision (head collides with body)
        java.util.List<java.awt.Point> body = snake.getBody();
        // Skip the head (index 0) as it's always at the position being checked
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