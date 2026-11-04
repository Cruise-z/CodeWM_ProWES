/**
 * Map class represents the game grid and handles collision detection.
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
     * @param width  Width of the map
     * @param height Height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given position is within the map boundaries.
     *
     * @param position Position to check
     * @return true if position is within map boundaries, false otherwise
     */
    public boolean isValidPosition(Position position) {
        if (position == null) {
            return false;
        }
        return position.x >= 0 && position.x < width && position.y >= 0 && position.y < height;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     *
     * @param position Position to check
     * @return true if position is occupied by snake, false otherwise
     */
    public boolean isOccupiedBySnake(Position position) {
        // This method requires access to snake's body positions
        // Since Snake is not directly accessible from Map, this implementation
        // assumes that collision checking is handled elsewhere or through a callback
        // For now, we return false as a placeholder
        return false;
    }
    
    /**
     * Checks for collisions between snake and map boundaries or self.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            return true;
        }
        
        // Check boundary collision
        Position head = snake.getHead();
        if (!isValidPosition(head)) {
            return true;
        }
        
        // Check self collision
        return snake.collidesWithSelf();
    }
    
    /**
     * Gets the width of the map.
     *
     * @return Width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return Height of the map
     */
    public int getHeight() {
        return height;
    }
}