/**
 * Map class represents the game map where snake moves and collisions are detected.
 * This class handles map boundaries and collision detection logic.
 */
public class Map {
    /** The width of the game map */
    private static final int WIDTH = 20;
    
    /** The height of the game map */
    private static final int HEIGHT = 20;
    
    /**
     * Checks if the given snake collides with the map boundaries or itself.
     * 
     * @param snake the snake to check for collisions
     * @return true if collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Check boundary collision
        if (checkBoundaryCollision(snake)) {
            return true;
        }
        
        // Check self collision
        if (snake.checkSelfCollision()) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Checks if the snake's head hits the map boundaries.
     * 
     * @param snake the snake to check for boundary collision
     * @return true if boundary collision occurred, false otherwise
     */
    private boolean checkBoundaryCollision(Snake snake) {
        java.awt.Point head = snake.getHead();
        
        // Check if head is outside the map boundaries
        return head.x < 0 || head.x >= WIDTH || head.y < 0 || head.y >= HEIGHT;
    }
    
    /**
     * Gets the width of the game map.
     * 
     * @return the width of the map
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the game map.
     * 
     * @return the height of the map
     */
    public int getHeight() {
        return HEIGHT;
    }
}