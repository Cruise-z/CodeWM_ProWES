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
     * @param width  the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given position collides with the map boundaries.
     *
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @return true if the position is outside the map boundaries, false otherwise
     */
    public boolean isOutOfBounds(int x, int y) {
        return x < 0 || x >= width || y < 0 || y >= height;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     * This method should be called with the snake's body positions.
     *
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @return true if the position is occupied, false otherwise
     */
    public boolean isOccupied(int x, int y) {
        // This method would typically check against snake body positions
        // For now, we'll assume it's implemented elsewhere or return false
        // since we don't have direct access to snake body in this class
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
        
        // Check boundary collision
        if (isOutOfBounds(head.x, head.y)) {
            return true;
        }
        
        // Check self-collision (excluding the head)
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