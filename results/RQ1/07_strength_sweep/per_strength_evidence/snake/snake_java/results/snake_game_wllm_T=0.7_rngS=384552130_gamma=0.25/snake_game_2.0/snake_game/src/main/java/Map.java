/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It defines the boundaries of the game area and provides methods for collision detection.
 */
public class Map {
    /** The width of the game map in cells */
    private final int width;
    
    /** The height of the game map in cells */
    private final int height;
    
    /**
     * Default constructor for the Map class.
     * Initializes the game map with default dimensions.
     */
    public Map() {
        // Set default map size
        this.width = 20;
        this.height = 20;
    }
    
    /**
     * Constructor for the Map class with specified dimensions.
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
     * 
     * @param snake the snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        Snake.Point head = snake.getHead();
        
        // Check boundary collisions
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self-collision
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