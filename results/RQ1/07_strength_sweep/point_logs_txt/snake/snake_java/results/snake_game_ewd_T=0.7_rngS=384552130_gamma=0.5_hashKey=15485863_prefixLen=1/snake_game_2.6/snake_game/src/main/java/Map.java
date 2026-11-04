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
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        int[] head = snake.getHead();
        int headX = head[0];
        int headY = head[1];
        
        // Check collision with map boundaries
        if (headX < 0 || headX >= WIDTH || headY < 0 || headY >= HEIGHT) {
            return true;
        }
        
        // Check collision with snake's own body
        int[][] body = snake.getBody();
        for (int i = 1; i < body.length; i++) {
            if (headX == body[i][0] && headY == body[i][1]) {
                return true;
            }
        }
        
        // No collision detected
        return false;
    }
}