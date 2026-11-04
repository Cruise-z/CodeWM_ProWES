/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides map dimensions.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** The snake entity that interacts with the map */
    private Snake snake;
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = 20;
        this.height = 20;
        this.snake = null;
    }
    
    /**
     * Constructor for the Map class with specified dimensions.
     *
     * @param width The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.snake = null;
    }
    
    /**
     * Sets the snake entity that will interact with this map.
     *
     * @param snake The snake to associate with this map
     */
    public void setSnake(Snake snake) {
        this.snake = snake;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        java.awt.Point head = snake.getHead();
        
        // Check collision with walls
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check collision with self (skip the head when checking)
        java.util.List<java.awt.Point> body = snake.getBody();
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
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
     * Gets the snake associated with this map.
     *
     * @return The snake entity
     */
    public Snake getSnake() {
        return snake;
    }
}