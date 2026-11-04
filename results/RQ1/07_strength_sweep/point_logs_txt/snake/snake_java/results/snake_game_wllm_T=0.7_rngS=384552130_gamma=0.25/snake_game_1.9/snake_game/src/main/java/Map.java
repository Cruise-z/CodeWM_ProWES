/**
 * Map class represents the game map where snake moves and collisions are detected.
 * This class handles map boundaries and collision detection logic.
 */
public class Map {
    /** Width of the game map */
    private int width;
    
    /** Height of the game map */
    private int height;
    
    /** Default width of the game map */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default height of the game map */
    private static final int DEFAULT_HEIGHT = 20;

    /**
     * Constructor for the Map class.
     * Initializes the game map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor for the Map class with custom dimensions.
     *
     * @param width the width of the game map
     * @param height the height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks for collisions between the snake and the game boundaries or itself.
     * Collision occurs when the snake head goes out of bounds or collides with itself.
     *
     * @param snake the snake entity to check collision for
     * @return true if collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            return true;
        }
        
        // Get the head position of the snake
        java.awt.Point head = snake.getHead();
        
        // Check if head is out of bounds
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check for self collision
        return snake.checkSelfCollision();
    }
    
    /**
     * Gets the width of the game map.
     *
     * @return the width of the game map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return the height of the game map
     */
    public int getHeight() {
        return height;
    }
}