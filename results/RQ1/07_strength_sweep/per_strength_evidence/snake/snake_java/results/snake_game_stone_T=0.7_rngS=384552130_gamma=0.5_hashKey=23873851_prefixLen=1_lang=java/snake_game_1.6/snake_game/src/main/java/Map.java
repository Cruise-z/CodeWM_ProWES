/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions.
 */
public class Map {
    // Default map dimensions
    private static final int WIDTH = 20;
    private static final int HEIGHT = 20;
    
    /**
     * Checks if a given point is within the bounds of the map.
     *
     * @param point The point to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isInBounds(java.awt.Point point) {
        return point.x >= 0 && point.x < WIDTH && point.y >= 0 && point.y < HEIGHT;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        java.awt.Point head = snake.getHead();
        
        // Check if head is out of bounds
        if (!isInBounds(head)) {
            return true;
        }
        
        // Check if snake collides with itself
        return snake.collidesWithSelf();
    }
}