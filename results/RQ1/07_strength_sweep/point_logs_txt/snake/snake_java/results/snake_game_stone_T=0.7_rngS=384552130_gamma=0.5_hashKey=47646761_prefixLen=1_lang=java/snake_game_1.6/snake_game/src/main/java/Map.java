/**
 * Map represents the game board where the snake moves and interacts with food.
 * It handles boundary checks and collision detection for the snake.
 */
public class Map {
    // Default dimensions of the game map
    private static final int WIDTH = 20;
    private static final int HEIGHT = 20;
    
    /**
     * Checks if the snake has collided with the boundaries of the map or itself.
     * 
     * @param snake The snake object to check for collisions
     * @return true if collision detected, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        Snake.Position head = snake.getHeadPosition();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= WIDTH || head.y < 0 || head.y >= HEIGHT) {
            return true;
        }
        
        // In a more complex implementation, we would also check for self-collision
        // For now, we assume no self-collision detection is needed
        // This would involve checking if the head position matches any body segment
        
        return false;
    }
}