/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides information about map dimensions.
 */
public class Map {
    /** Width of the game map */
    private int width;
    
    /** Height of the game map */
    private int height;
    
    /** The snake entity on the map */
    private Snake snake;
    
    /** Default constructor initializes map with default dimensions */
    public Map() {
        this.width = 20;
        this.height = 20;
        this.snake = new Snake();
    }
    
    /**
     * Checks if the snake has collided with the boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get snake head position
        Snake.Position head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self collision (excluding head)
        for (int i = 0; i < snake.getBody().size(); i++) {
            if (head.equals(snake.getBody().get(i))) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Gets the width of the game map.
     *
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Gets the snake entity on the map.
     *
     * @return The snake entity
     */
    public Snake getSnake() {
        return snake;
    }
}