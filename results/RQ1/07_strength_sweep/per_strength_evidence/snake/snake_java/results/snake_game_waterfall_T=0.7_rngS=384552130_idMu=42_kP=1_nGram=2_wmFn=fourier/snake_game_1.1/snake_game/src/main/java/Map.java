/**
 * Map class represents the game map where snake moves and collisions are detected.
 * It handles map boundaries and collision detection logic.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** Default width of the game map */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default height of the game map */
    private static final int DEFAULT_HEIGHT = 20;

    /**
     * Default constructor for Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor for Map class with specified dimensions.
     * 
     * @param width the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * 
     * @param snake the snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Check if snake head hits the boundary
        java.awt.Point head = snake.getHead();
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check if snake collides with itself
        return snake.checkSelfCollision();
    }
    
    /**
     * Gets the width of the game map.
     * 
     * @return the width of the map
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the game map.
     * 
     * @return the height of the map
     */
    public int getHeight() {
        return this.height;
    }
}