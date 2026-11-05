/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles map dimensions and collision detection logic.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** The minimum x-coordinate boundary */
    private static final int MIN_X = 0;
    
    /** The minimum y-coordinate boundary */
    private static final int MIN_Y = 0;
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with standard dimensions.
     */
    public Map() {
        // Initialize map with standard dimensions (20x20 grid)
        this.width = 20;
        this.height = 20;
    }
    
    /**
     * Checks if the snake has collided with the map boundaries or itself.
     * 
     * @param snake the snake entity to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Check collision with boundaries
        if (snake.getHeadX() < MIN_X || snake.getHeadX() >= width ||
            snake.getHeadY() < MIN_Y || snake.getHeadY() >= height) {
            return true;
        }
        
        // Check collision with self (simplified implementation)
        // In a full implementation, this would check against the entire snake body
        return snake.checkSelfCollision();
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