/**
 * Map class represents the game map where snake moves and collisions are detected.
 * It handles boundary checking and collision detection logic.
 */
public class Map {
    /** Width of the game map */
    private final int width;
    
    /** Height of the game map */
    private final int height;
    
    /**
     * Default constructor for Map class.
     * Initializes map with default dimensions.
     */
    public Map() {
        this.width = 20;
        this.height = 20;
    }
    
    /**
     * Constructor for Map class with custom dimensions.
     *
     * @param width  The width of the game map
     * @param height The height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if the snake has collided with the boundaries of the map.
     * Also checks for self-collision.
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
}