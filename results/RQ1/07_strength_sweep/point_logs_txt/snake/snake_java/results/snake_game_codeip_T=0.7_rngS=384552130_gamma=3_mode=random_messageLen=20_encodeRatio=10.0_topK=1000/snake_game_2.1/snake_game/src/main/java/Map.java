/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks if positions are occupied.
 */
public class Map {
    // Default width and height of the game map
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Width and height of the map
    private final int width;
    private final int height;
    
    /**
     * Constructor for Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor for Map class with custom dimensions.
     *
     * @param width  the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given position is within the boundaries of the map.
     *
     * @param position the position to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isValidPosition(java.awt.Point position) {
        return position.x >= 0 && position.x < width && position.y >= 0 && position.y < height;
    }
    
    /**
     * Checks if a given position is occupied by the snake or other obstacles.
     * For simplicity, this implementation only checks if the position is within the map boundaries.
     * In a more complex implementation, this would check against snake body segments.
     *
     * @param position the position to check
     * @return true if the position is occupied, false otherwise
     */
    public boolean isOccupied(java.awt.Point position) {
        // Simple implementation: just check if position is within map boundaries
        // In a real implementation, this would also check if the position is occupied by the snake
        return !isValidPosition(position);
    }
    
    /**
     * Checks for collision between the snake and the map boundaries or itself.
     * This method checks if the snake's head is outside the map boundaries or collides with itself.
     *
     * @param snake the snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        java.awt.Point head = snake.getHeadPosition();
        
        // Check if head is outside the map boundaries
        if (!isValidPosition(head)) {
            return true;
        }
        
        // Check if head collides with any part of the snake's body
        // (excluding the head itself)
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