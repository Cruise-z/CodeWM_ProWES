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
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        Position head = snake.getHeadPosition();
        
        // Check boundary collision
        if (head.getX() < 0 || head.getX() >= WIDTH || 
            head.getY() < 0 || head.getY() >= HEIGHT) {
            return true;
        }
        
        // In a more complex implementation, this would also check for self-collision
        // For now, we assume no self-collision logic is implemented in the basic version
        
        return false;
    }
}