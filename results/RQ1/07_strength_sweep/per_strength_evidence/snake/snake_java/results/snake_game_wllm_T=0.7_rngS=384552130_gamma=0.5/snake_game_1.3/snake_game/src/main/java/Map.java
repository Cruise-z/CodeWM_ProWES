/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It provides methods for checking collisions and managing the game boundaries.
 */
public class Map {
    /** Width of the game map */
    private static final int WIDTH = 20;
    
    /** Height of the game map */
    private static final int HEIGHT = 20;
    
    /**
     * Checks if the snake has collided with the boundaries of the map or itself.
     * 
     * @param snake The snake entity to check for collisions
     * @return true if collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head position of the snake
        java.awt.Point head = snake.getHead();
        
        // Check if head is outside the map boundaries
        if (head.x < 0 || head.x >= WIDTH || head.y < 0 || head.y >= HEIGHT) {
            return true;
        }
        
        // Check if head collides with any body segment (excluding the head itself)
        java.util.List<java.awt.Point> body = snake.getBody();
        for (int i = 1; i < body.size(); i++) {  // Start from index 1 to skip head
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        
        // No collision detected
        return false;
    }
}