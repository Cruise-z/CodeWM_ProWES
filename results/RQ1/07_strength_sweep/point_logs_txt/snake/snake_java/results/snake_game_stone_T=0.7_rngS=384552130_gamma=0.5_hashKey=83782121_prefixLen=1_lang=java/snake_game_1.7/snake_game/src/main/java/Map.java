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
     * Checks if a given position is within the bounds of the map.
     *
     * @param position the position to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isValidPosition(java.awt.Point position) {
        return position.x >= 0 && position.x < width && 
               position.y >= 0 && position.y < height;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     * This method assumes the snake's body is accessible through a provided method.
     *
     * @param position the position to check
     * @param snake    the snake object to check against
     * @return true if the position is occupied by the snake, false otherwise
     */
    public boolean isOccupied(java.awt.Point position, Snake snake) {
        // Check if position is within map boundaries
        if (!isValidPosition(position)) {
            return true;
        }
        
        // Check if position matches any snake body part
        for (java.awt.Point bodyPart : snake.getBody()) {
            if (bodyPart.equals(position)) {
                return true;
            }
        }
        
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
        
        // Check if head is outside the map boundaries
        if (!isValidPosition(head)) {
            return true;
        }
        
        // Check if head collides with any part of the snake's body (excluding the head itself)
        java.util.List<java.awt.Point> body = snake.getBody();
        for (int i = 1; i < body.size(); i++) { // Start from index 1 to skip head
            if (body.get(i).equals(head)) {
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