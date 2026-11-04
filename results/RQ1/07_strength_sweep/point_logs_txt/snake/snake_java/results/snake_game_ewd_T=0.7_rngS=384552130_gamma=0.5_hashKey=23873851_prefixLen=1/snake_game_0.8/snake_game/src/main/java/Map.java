/**
 * Map represents the game grid and handles collision detection.
 * It defines the boundaries of the game area and checks if the snake collides with walls or itself.
 */
public class Map {
    private static final int WIDTH = 20;
    private static final int HEIGHT = 20;
    
    /**
     * Checks if the snake has collided with the boundaries of the map or with itself.
     *
     * @param snake the snake to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        Snake.Position head = snake.getHead();
        
        // Check if head is outside the map boundaries
        if (head.x < 0 || head.x >= WIDTH || head.y < 0 || head.y >= HEIGHT) {
            return true;
        }
        
        // Check if head collides with any part of the body
        for (int i = 0; i < snake.getBody().size(); i++) {
            Snake.Position segment = snake.getBody().get(i);
            if (head.equals(segment)) {
                return true;
            }
        }
        
        // No collision detected
        return false;
    }
}