/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions
 * between the snake and the map edges or itself.
 */
public class Map {
    // Width of the game map
    private static final int WIDTH = 20;
    
    // Height of the game map
    private static final int HEIGHT = 20;
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * 
     * @param snake the snake object to check for collisions
     * @return true if a collision is detected, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head position of the snake
        Position head = snake.getHead();
        
        // Check collision with map boundaries
        if (head.x < 0 || head.x >= WIDTH || head.y < 0 || head.y >= HEIGHT) {
            return true;
        }
        
        // Check collision with snake's own body
        Position[] body = snake.getBody();
        for (int i = 1; i < body.length; i++) {
            if (head.equals(body[i])) {
                return true;
            }
        }
        
        // No collision detected
        return false;
    }
}