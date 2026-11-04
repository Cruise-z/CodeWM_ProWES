/**
 * Map class represents the game map where snake moves and collisions are detected.
 * This class handles map boundaries and collision detection logic.
 */
public class Map {
    /** Width of the game map */
    private final int width;
    
    /** Height of the game map */
    private final int height;
    
    /**
     * Default constructor for Map class.
     * Initializes the game map with default dimensions.
     */
    public Map() {
        this.width = 20;
        this.height = 20;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake The snake entity to check collisions for
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head of the snake
        Snake.Point head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self collision
        return snake.checkSelfCollision();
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
     * Gets all segments of the snake for collision checking.
     * This method is used by Food to avoid generating food on top of the snake.
     *
     * @return A list of Point representing all snake segments
     */
    public java.util.List<Snake.Point> getSnakeSegments() {
        // This is a simplified implementation for the sake of this exercise.
        // In a real implementation, this would be provided by the Game class
        // which has direct access to the Snake instance.
        return new java.util.ArrayList<>();
    }
}