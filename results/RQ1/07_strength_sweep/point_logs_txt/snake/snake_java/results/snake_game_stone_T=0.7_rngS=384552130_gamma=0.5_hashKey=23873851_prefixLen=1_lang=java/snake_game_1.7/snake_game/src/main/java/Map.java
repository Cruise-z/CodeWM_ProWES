/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions.
 */
public class Map {
    // Default map dimensions
    private static final int WIDTH = 20;
    private static final int HEIGHT = 20;
    
    /**
     * Checks if the snake collides with the map boundaries or with itself.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get snake head position
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= WIDTH || head.y < 0 || head.y >= HEIGHT) {
            return true;
        }
        
        // Check self collision
        return snake.collidesWithSelf();
    }
}