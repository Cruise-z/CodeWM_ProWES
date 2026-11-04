/**
 * Map class represents the game map where all elements exist.
 * It handles map boundaries, collision detection, and position validation.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        // Set default map dimensions
        this.width = 20;
        this.height = 20;
    }
    
    /**
     * Checks if a given position collides with the map boundaries.
     * 
     * @param position The position to check for collision
     * @return true if the position is outside the map boundaries, false otherwise
     */
    public boolean checkBoundaryCollision(java.awt.Point position) {
        // Check if position is outside the map boundaries
        return position.x < 0 || position.x >= width || position.y < 0 || position.y >= height;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     * 
     * @param position The position to check for occupancy
     * @return true if the position is occupied by the snake, false otherwise
     */
    public boolean isOccupied(java.awt.Point position) {
        // For now, we'll assume the snake is managed externally
        // In a full implementation, this would check against snake body positions
        // For this exercise, we'll just return false to allow food generation anywhere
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
        if (checkBoundaryCollision(head)) {
            return true;
        }
        
        // Check self-collision (head hitting body)
        java.util.List<java.awt.Point> body = snake.getBody();
        // Skip the head (index 0) as it's always at the collision point
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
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