/**
 * Map represents the game arena where the snake moves and interacts with food.
 * It handles boundaries, collision detection, and provides information about the snake's body.
 */
public class Map {
    // Default width and height of the game map
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Dimensions of the map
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
     * @param width  Width of the map
     * @param height Height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Checks if a given position is within the boundaries of the map.
     *
     * @param position The position to check
     * @return true if position is within map boundaries, false otherwise
     */
    public boolean isWithinBounds(java.awt.Point position) {
        return position.x >= 0 && position.x < width && 
               position.y >= 0 && position.y < height;
    }

    /**
     * Checks for collisions between the snake and various elements on the map.
     * Collision occurs if snake hits the boundary or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if collision detected, false otherwise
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

    /**
     * Gets the current body of the snake for food generation purposes.
     * Note: This method is needed for food generation to avoid placing food on snake.
     *
     * @return The snake's body segments
     */
    public java.util.List<java.awt.Point> getSnakeBody() {
        // This method would normally be called from Food class
        // In a real implementation, we'd need a way to access snake's body
        // For now, returning an empty list as placeholder
        return new java.util.ArrayList<>();
    }
}