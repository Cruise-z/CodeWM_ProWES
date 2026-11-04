/**
 * Map class represents the game map where snake moves and collisions are detected.
 * It handles boundary checking and collision detection with walls and snake body.
 */
public class Map {
    /** Width of the game map */
    private static final int WIDTH = 20;
    
    /** Height of the game map */
    private static final int HEIGHT = 20;
    
    /**
     * Checks if the snake has collided with the boundaries or itself.
     * 
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        java.awt.Point head = snake.getHead();
        
        // Check if head hits the wall
        if (head.x < 0 || head.x >= WIDTH || head.y < 0 || head.y >= HEIGHT) {
            return true;
        }
        
        // Check if head collides with body
        java.util.List<java.awt.Point> body = snake.getBody();
        // Skip the head when checking for body collision
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        
        return false;
    }
}