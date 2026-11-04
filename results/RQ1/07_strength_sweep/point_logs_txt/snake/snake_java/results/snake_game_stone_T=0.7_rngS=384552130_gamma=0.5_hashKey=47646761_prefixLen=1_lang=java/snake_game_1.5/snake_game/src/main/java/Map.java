/**
 * Map represents the game board where the snake moves and interacts with food.
 * It handles boundary checks and collision detection for the snake.
 */
public class Map {
    // Default dimensions of the game map
    private static final int WIDTH = 20;
    private static final int HEIGHT = 20;
    
    /**
     * Checks if the snake has collided with the boundaries of the map.
     * 
     * @param snake The snake object to check for collisions
     * @return true if the snake has collided with the map boundaries, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        int[] head = snake.getHead();
        int x = head[0];
        int y = head[1];
        
        // Check if snake head is outside the map boundaries
        if (x < 0 || x >= WIDTH || y < 0 || y >= HEIGHT) {
            return true;
        }
        
        // In a more complex implementation, this could also check for
        // self-collision (snake hitting its own body)
        // For now, we assume no self-collision detection
        
        return false;
    }
}