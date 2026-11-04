/**
 * Map class represents the game map in the Snake game.
 * It handles map boundaries and collision detection for the snake.
 */
public class Map {
    // Default map dimensions
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Map dimensions
    private int width;
    private int height;
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor for the Map class with custom dimensions.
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
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        int[] head = snake.getHead();
        
        // Check collision with map boundaries
        if (head[0] < 0 || head[0] >= this.width || head[1] < 0 || head[1] >= this.height) {
            return true;
        }
        
        // Check collision with snake's own body
        // We skip the head (index 0) as it's the part that moves
        for (int i = 1; i < snake.getBodyLength(); i++) {
            if (head[0] == snake.getBodySegment(i)[0] && head[1] == snake.getBodySegment(i)[1]) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Gets the width of the map.
     * 
     * @return the width of the map
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the map.
     * 
     * @return the height of the map
     */
    public int getHeight() {
        return this.height;
    }
}