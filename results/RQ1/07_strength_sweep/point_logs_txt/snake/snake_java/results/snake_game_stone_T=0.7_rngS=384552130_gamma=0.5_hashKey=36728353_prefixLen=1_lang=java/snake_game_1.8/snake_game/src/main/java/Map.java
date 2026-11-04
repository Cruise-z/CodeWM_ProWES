/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides information about the map dimensions.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** The snake entity to check for collisions */
    private Snake snake;
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = 20;
        this.height = 20;
        this.snake = null;
    }
    
    /**
     * Constructor for the Map class with specified dimensions.
     *
     * @param width The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.snake = null;
    }
    
    /**
     * Checks if a given position collides with the map boundaries.
     *
     * @param position The position to check
     * @return true if the position is outside the map boundaries, false otherwise
     */
    public boolean isOutOfBounds(java.awt.Point position) {
        return position.x < 0 || position.x >= width || position.y < 0 || position.y >= height;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     *
     * @param position The position to check
     * @return true if the position is occupied by the snake, false otherwise
     */
    public boolean isOccupiedBySnake(java.awt.Point position) {
        if (snake == null) {
            return false;
        }
        
        for (java.awt.Point part : snake.getParts()) {
            if (part.equals(position)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        this.snake = snake;
        
        // Get the snake's head position
        java.awt.Point head = snake.getHead();
        
        // Check if head is out of bounds
        if (isOutOfBounds(head)) {
            return true;
        }
        
        // Check if head collides with body
        if (isOccupiedBySnake(head)) {
            // Special case: head can occupy the same position as the first body segment
            // But we need to check if the head collides with any other body segment
            java.util.List<java.awt.Point> parts = snake.getParts();
            for (int i = 1; i < parts.size(); i++) {
                if (parts.get(i).equals(head)) {
                    return true;
                }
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
}