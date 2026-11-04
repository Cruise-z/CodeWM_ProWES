/**
 * Map class represents the game map where snake moves and collisions are detected.
 * It handles boundary checking and collision detection with walls and snake's own body.
 */
public class Map {
    /** Width of the game map */
    private final int width;
    
    /** Height of the game map */
    private final int height;
    
    /** Default constructor initializes a map with standard dimensions */
    public Map() {
        this.width = 20;
        this.height = 20;
    }
    
    /**
     * Checks if the snake has collided with the map boundaries or itself.
     *
     * @param snake the snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        Position head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self collision
        if (snake.collidesWithSelf()) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Gets the width of the game map.
     *
     * @return the width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }
}