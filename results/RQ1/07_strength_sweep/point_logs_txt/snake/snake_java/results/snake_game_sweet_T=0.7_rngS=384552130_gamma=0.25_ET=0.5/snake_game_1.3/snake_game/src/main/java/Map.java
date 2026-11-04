/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection for the snake within the game boundaries.
 */
public class Map {
    /** Width of the game map */
    private static final int WIDTH = 20;
    
    /** Height of the game map */
    private static final int HEIGHT = 20;
    
    /**
     * Checks if the snake collides with the map boundaries or itself.
     * 
     * @param snake the snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        Snake.Position head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= WIDTH || head.y < 0 || head.y >= HEIGHT) {
            return true;
        }
        
        // Check self collision (skip the head when checking body segments)
        for (int i = 0; i < snake.getBody().size(); i++) {
            Snake.Position segment = snake.getBody().get(i);
            if (head.equals(segment)) {
                return true;
            }
        }
        
        return false;
    }
}