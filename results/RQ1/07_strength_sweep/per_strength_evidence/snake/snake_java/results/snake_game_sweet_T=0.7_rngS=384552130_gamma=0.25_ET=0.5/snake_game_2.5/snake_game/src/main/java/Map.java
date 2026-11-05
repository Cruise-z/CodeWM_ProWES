/**
 * Map class represents the game map where snake moves and collisions are detected.
 * This class handles boundary checking and collision detection logic.
 */
public class Map {
    /** The width of the game map */
    private static final int WIDTH = 20;
    
    /** The height of the game map */
    private static final int HEIGHT = 20;
    
    /**
     * Checks if the snake has collided with the boundaries or itself.
     *
     * @param snake the snake entity to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head of the snake
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= WIDTH || head.y < 0 || head.y >= HEIGHT) {
            return true;
        }
        
        // Check self collision (skip the head when checking)
        java.util.List<java.awt.Point> segments = snake.getSegments();
        for (int i = 1; i < segments.size(); i++) {
            if (head.equals(segments.get(i))) {
                return true;
            }
        }
        
        return false;
    }
}