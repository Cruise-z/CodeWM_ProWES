/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks if positions are occupied.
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
     * Checks if a given position is within the boundaries of the map.
     *
     * @param position The position to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(java.awt.Point position) {
        if (position == null) {
            return false;
        }
        
        return position.x >= 0 && position.x < width && 
               position.y >= 0 && position.y < height;
    }
    
    /**
     * Checks if a given position is occupied by any snake segment.
     * This method should be called with the snake's body segments.
     *
     * @param position The position to check
     * @return true if the position is occupied, false otherwise
     */
    public boolean isOccupied(java.awt.Point position) {
        // This method would typically check against the snake's body segments
        // For now, we'll assume it's not occupied as we don't have direct access to snake segments
        // In a full implementation, this would need to be passed the snake's body or have access to it
        return false;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            return true;
        }
        
        // Check if snake head is outside the map boundaries
        java.awt.Point head = snake.getHead();
        if (!isWithinBounds(head)) {
            return true;
        }
        
        // Check if snake collides with itself
        return snake.collidesWithSelf();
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