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
     * Checks if a given position collides with the map boundaries.
     * Also checks if the position is outside the valid game area.
     *
     * @param position the position to check
     * @return true if the position is outside the map boundaries, false otherwise
     */
    public boolean isOutOfBounds(java.awt.Point position) {
        return position.x < 0 || position.x >= width || position.y < 0 || position.y >= height;
    }
    
    /**
     * Checks if a given position is occupied by the snake's body.
     * This method is used to ensure food doesn't spawn on top of the snake.
     *
     * @param position the position to check
     * @return true if the position is occupied, false otherwise
     */
    public boolean isPositionOccupied(java.awt.Point position) {
        // In a real implementation, this would check against the snake's body segments
        // For now, we assume no positions are occupied for simplicity
        // In a full implementation, this would iterate through the snake's body
        return false;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * This method determines if the game should end due to a collision.
     *
     * @param snake the snake to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        java.awt.Point head = snake.getHead();
        
        // Check if head is out of bounds
        if (isOutOfBounds(head)) {
            return true;
        }
        
        // Check if head collides with any body segment (excluding the head itself)
        java.util.List<java.awt.Point> body = snake.getBody();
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