/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions
 * between the snake and the map boundaries or obstacles.
 */
public class Map {
    // Default dimensions of the game map
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Width and height of the map
    private final int width;
    private final int height;
    
    /**
     * Default constructor creates a map with default dimensions.
     */
    public Map() {
        this(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
    
    /**
     * Constructor with custom dimensions.
     *
     * @param width  the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given position is within the boundaries of the map.
     *
     * @param x the x-coordinate to check
     * @param y the y-coordinate to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or obstacles.
     * This method checks if the snake's head is outside the map bounds or collides
     * with itself.
     *
     * @param snake the snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head position of the snake
        int[] head = snake.getHead();
        int headX = head[0];
        int headY = head[1];
        
        // Check if head is outside map boundaries
        if (!isWithinBounds(headX, headY)) {
            return true;
        }
        
        // Check if snake collides with itself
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