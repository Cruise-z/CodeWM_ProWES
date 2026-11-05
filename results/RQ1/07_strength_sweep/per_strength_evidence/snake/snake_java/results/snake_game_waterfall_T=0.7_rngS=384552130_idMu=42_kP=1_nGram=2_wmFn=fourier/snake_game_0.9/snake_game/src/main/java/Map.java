/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It defines the boundaries of the game area and provides methods for collision detection.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** Default constructor initializes a standard map size */
    public Map() {
        this.width = 20;
        this.height = 20;
    }
    
    /**
     * Checks if the snake has collided with the boundaries of the map or itself.
     *
     * @param snake the snake entity to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        Position head = snake.getHead();
        
        // Check boundary collision
        if (head.getX() < 0 || head.getX() >= width || 
            head.getY() < 0 || head.getY() >= height) {
            return true;
        }
        
        // Check self-collision (excluding the head)
        for (Position segment : snake.getBody()) {
            if (head.equals(segment)) {
                return true;
            }
        }
        
        // No collision detected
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