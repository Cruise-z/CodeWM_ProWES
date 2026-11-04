/**
 * Map class represents the game map where the snake moves and interacts with food.
 * It handles map boundaries, collision detection, and checking if positions are occupied.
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
     * Checks if a given point is within the boundaries of the map.
     *
     * @param point The point to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(java.awt.Point point) {
        return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
    }
    
    /**
     * Checks if a given point is occupied by the snake.
     * This method assumes the snake's body segments are accessible through a getter method.
     *
     * @param point The point to check
     * @return true if the point is occupied by the snake, false otherwise
     */
    public boolean isOccupied(java.awt.Point point) {
        // This method would typically interact with the Snake class
        // For now, we'll assume it's checked elsewhere or implement a simple check
        // In a full implementation, this would iterate through snake body segments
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
        
        // Check boundary collision
        if (!isWithinBounds(head)) {
            return true;
        }
        
        // Check self-collision (head collides with any body segment)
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