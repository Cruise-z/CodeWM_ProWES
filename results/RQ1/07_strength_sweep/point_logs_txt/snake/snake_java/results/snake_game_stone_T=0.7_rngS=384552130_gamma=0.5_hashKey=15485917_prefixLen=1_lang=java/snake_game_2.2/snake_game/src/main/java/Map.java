/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection for the snake within the game world.
 */
public class Map {
    /** The width of the game map */
    private static final int WIDTH = 20;
    
    /** The height of the game map */
    private static final int HEIGHT = 20;
    
    /** The default boundary for the map */
    private static final java.awt.Point DEFAULT_BOUNDARY = new java.awt.Point(WIDTH, HEIGHT);

    /**
     * Checks if the snake collides with the map boundaries or itself.
     *
     * @param snake the snake entity to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        java.awt.Point head = snake.getHead();
        
        // Check if head is outside the map boundaries
        if (head.x < 0 || head.x >= WIDTH || head.y < 0 || head.y >= HEIGHT) {
            return true;
        }
        
        // Check if head collides with any body segment (excluding the head itself)
        java.util.List<java.awt.Point> body = snake.getBody();
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        
        // No collision detected
        return false;
    }
}