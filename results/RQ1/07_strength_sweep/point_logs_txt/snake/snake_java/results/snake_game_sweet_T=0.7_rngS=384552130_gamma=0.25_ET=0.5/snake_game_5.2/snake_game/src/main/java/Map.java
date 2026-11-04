/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It provides information about map dimensions and checks if positions are occupied.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /**
     * Constructor for Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        // Set default map dimensions
        this.width = 20;
        this.height = 20;
    }
    
    /**
     * Checks if a given position is within the boundaries of the map.
     * 
     * @param position The position to check
     * @return true if the position is within map boundaries, false otherwise
     */
    public boolean isInBounds(java.awt.Point position) {
        return position.x >= 0 && position.x < width && 
               position.y >= 0 && position.y < height;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     * 
     * @param position The position to check
     * @return true if the position is occupied by the snake, false otherwise
     */
    public boolean isOccupiedBySnake(java.awt.Point position) {
        // This method would typically check against snake segments
        // For now, we'll assume no collision detection with snake body
        // Implementation would depend on how snake segments are accessed
        return false;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * 
     * @param snake The snake to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
        if (!isInBounds(head)) {
            return true;
        }
        
        // Check self-collision (head collides with body)
        // Iterate through snake segments except the head
        for (int i = 1; i < snake.getSegments().size(); i++) {
            if (head.equals(snake.getSegments().get(i))) {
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