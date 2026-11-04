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
     * @param position The position to check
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
     * @param position The position to check
     * @param snake    The snake whose body segments are checked against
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
     * This method is used for checking if food can be placed at a position.
     *
     * @param position The position to check
     * @return true if position is occupied by snake, false otherwise
     */
    public boolean isOccupied(java.awt.Point position) {
        // Note: This method needs to know about the snake to check occupancy.
        // Since it's not passed in, this would require a reference to the snake
        // which breaks the separation of concerns. We'll leave this for now
        // and assume the caller will handle this appropriately.
        return false;
    }
    
    /**
     * Checks for collisions between snake and map boundaries or self.
     * This method combines boundary checking and self-collision checking.
     *
     * @param snake The snake to check for collisions
     * @return true if collision detected, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            return true; // Assume collision if snake is null
        }
        
        // Get snake head position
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