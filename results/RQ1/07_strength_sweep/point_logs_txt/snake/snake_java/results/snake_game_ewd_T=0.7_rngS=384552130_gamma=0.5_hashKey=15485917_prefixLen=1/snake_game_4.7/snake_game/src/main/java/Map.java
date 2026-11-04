/**
 * Map class represents the game map.
 * It handles map dimensions and collision detection.
 */
public class Map {
    /** The width of the game map */
    private final int width;
    
    /** The height of the game map */
    private final int height;
    
    /** Default map width */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default map height */
    private static final int DEFAULT_HEIGHT = 20;

    /**
     * Constructor initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor initializes the map with specified dimensions.
     *
     * @param width the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given position collides with the map boundaries.
     *
     * @param position the position to check
     * @return true if the position is outside the map boundaries, false otherwise
     */
    public boolean isOutOfBounds(Snake.Position position) {
        return position.x < 0 || position.x >= width || position.y < 0 || position.y >= height;
    }
    
    /**
     * Checks if the snake collides with the map boundaries or itself.
     *
     * @param snake the snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Check boundary collision
        if (isOutOfBounds(snake.getHead())) {
            return true;
        }
        
        // Check self collision (skip the head as it's always moving into that position)
        for (int i = 1; i < snake.getBody().size(); i++) {
            if (snake.getHead().equals(snake.getBody().get(i))) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Gets the width of the map.
     *
     * @return the width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}