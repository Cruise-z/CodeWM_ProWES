/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions
 * between the snake and the map edges or itself.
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
     * Constructor initializes the map with specified dimensions.
     *
     * @param width  the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Checks if the snake collides with the map boundaries or itself.
     *
     * @param snake the snake to check for collisions
     * @return true if collision detected, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head position of the snake
        Position head = snake.getHead();
        
        // Check collision with map boundaries
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check collision with self
        return snake.collidesWithSelf();
    }
    
    /**
     * Gets the width of the map.
     *
     * @return the width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }
}