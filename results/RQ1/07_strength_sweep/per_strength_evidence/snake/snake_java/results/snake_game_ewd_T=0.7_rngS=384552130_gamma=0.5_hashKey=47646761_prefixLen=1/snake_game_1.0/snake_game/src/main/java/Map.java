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
     * Constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
    
    /**
     * Constructor for the Map class with custom dimensions.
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
    public boolean isValidPosition(java.awt.Point position) {
        if (position == null) {
            return false;
        }
        
        return position.x >= 0 && position.x < width && 
               position.y >= 0 && position.y < height;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     * This method should be called with the snake's body segments.
     *
     * @param position Position to check
     * @param snake    Snake object to check against
     * @return true if position is occupied by snake, false otherwise
     */
    public boolean isOccupied(java.awt.Point position, Snake snake) {
        if (position == null || snake == null) {
            return false;
        }
        
        // Check if position matches any snake segment
        for (java.awt.Point segment : snake.getBody()) {
            if (position.equals(segment)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     * This method assumes the snake's body is passed as a parameter.
     *
     * @param position Position to check
     * @param body     List of snake body segments
     * @return true if position is occupied by snake, false otherwise
     */
    public boolean isOccupied(java.awt.Point position, java.util.List<java.awt.Point> body) {
        if (position == null || body == null) {
            return false;
        }
        
        // Check if position matches any snake segment
        for (java.awt.Point segment : body) {
            if (position.equals(segment)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * This method combines boundary checking and self-collision detection.
     *
     * @param snake Snake object to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            return true;
        }
        
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
        if (!isValidPosition(head)) {
            return true;
        }
        
        // Check self collision
        if (snake.collidesWithSelf()) {
            return true;
        }
        
        return false;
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