/**
 * Map class represents the game map where snake moves and collisions are detected.
 * It handles boundary checking and collision detection logic.
 */
public class Map {
    /** Width of the game map */
    private static final int WIDTH = 20;
    
    /** Height of the game map */
    private static final int HEIGHT = 20;
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get snake head position
        Snake.Position head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= WIDTH || head.y < 0 || head.y >= HEIGHT) {
            return true;
        }
        
        // Check self collision
        return snake.checkSelfCollision();
    }
}