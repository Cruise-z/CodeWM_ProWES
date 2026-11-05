/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It provides methods for checking collisions and managing map boundaries.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** The snake entity for collision detection */
    private Snake snake;
    
    /**
     * Default constructor for Map class.
     * Initializes the map with default dimensions and references.
     */
    public Map() {
        this.width = 20;
        this.height = 20;
        this.snake = null;
    }
    
    /**
     * Constructor for Map class with custom dimensions.
     *
     * @param width  The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.snake = null;
    }
    
    /**
     * Checks if the given position is within the map boundaries.
     *
     * @param position The position to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(java.awt.Point position) {
        return position.x >= 0 && position.x < width && position.y >= 0 && position.y < height;
    }
    
    /**
     * Checks if the given position collides with any snake segment.
     *
     * @param position The position to check for collision
     * @return true if there is a collision with the snake, false otherwise
     */
    public boolean isCollisionWithSnake(java.awt.Point position) {
        if (snake == null) {
            return false;
        }
        
        // Check if position collides with any snake segment
        for (java.awt.Point segment : snake.getSegments()) {
            if (segment.equals(position)) {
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
        
        // Check boundary collision
        if (!isWithinBounds(head)) {
            return true;
        }
        
        // Check self collision (excluding the tail since it will move)
        java.util.List<java.awt.Point> segments = snake.getSegments();
        for (int i = 0; i < segments.size(); i++) {
            java.awt.Point segment = segments.get(i);
            if (head.equals(segment) && i != 0) {  // Head collision with body
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Gets the width of the game map.
     *
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
}