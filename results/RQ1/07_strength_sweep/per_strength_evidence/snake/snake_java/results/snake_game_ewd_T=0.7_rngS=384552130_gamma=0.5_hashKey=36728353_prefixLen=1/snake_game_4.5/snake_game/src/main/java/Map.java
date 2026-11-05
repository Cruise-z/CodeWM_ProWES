/**
 * Map class represents the game map where all elements exist.
 * It handles map boundaries and collision detection.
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
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor for the Map class with specified dimensions.
     *
     * @param width Width of the map
     * @param height Height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Check collision with walls
        Snake.Position head = snake.getHead();
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check collision with self
        return snake.checkSelfCollision();
    }
    
    /**
     * Gets the width of the game map.
     *
     * @return The width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return The height
     */
    public int getHeight() {
        return height;
    }
}