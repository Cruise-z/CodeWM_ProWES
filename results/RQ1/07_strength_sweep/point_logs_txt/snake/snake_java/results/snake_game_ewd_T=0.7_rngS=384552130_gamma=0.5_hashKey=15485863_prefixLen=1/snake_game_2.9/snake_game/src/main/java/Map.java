/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions
 * between the snake and the map edges or the snake's own body.
 */
public class Map {
    // Default width of the game map
    private static final int DEFAULT_WIDTH = 20;
    
    // Default height of the game map
    private static final int DEFAULT_HEIGHT = 20;
    
    // Width of the game map
    private final int width;
    
    // Height of the game map
    private final int height;

    /**
     * Default constructor initializes the map with default dimensions.
     */
    public Map() {
        this(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }

    /**
     * Constructor that allows specifying custom map dimensions.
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
        // Get the head position of the snake
        int[] head = snake.getHead();
        
        // Check collision with map boundaries
        if (head[0] < 0 || head[0] >= width || head[1] < 0 || head[1] >= height) {
            return true;
        }
        
        // Check collision with self
        if (snake.collidesWithSelf()) {
            return true;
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